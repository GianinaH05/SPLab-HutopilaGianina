package farm.controller;

import farm.clase.Farm;
import farm.clase.FarmStatistics;
import farm.clase.Horse;
import farm.clase.Pen;
import farm.dto.FarmResponse;
import farm.dto.FarmStatisticsResponse;
import farm.repository.FarmRepository;
import farm.repository.HorseRepository;
import farm.repository.PenRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/farms")
@CrossOrigin(origins = "*")
public class FarmController {
    private final FarmRepository farmRepository;
    private final PenRepository penRepository;
    private final HorseRepository horseRepository;
    public FarmController(FarmRepository farmRepository, PenRepository penRepository, HorseRepository horseRepository){
        this.farmRepository = farmRepository;
        this. penRepository = penRepository;
        this.horseRepository = horseRepository;
    }
    @GetMapping
    public List<Farm> getAllFarms(){
        return farmRepository.findAll();
    }
    @PostMapping
    public Farm addFarm(@RequestBody Farm farm){
        return farmRepository.save(farm);
    }
    @PostMapping("/{farmId}/pens")
    public Pen addPen(@PathVariable Long farmId, @RequestBody Pen pen){
        Farm farm = farmRepository.findById(farmId).orElseThrow();
        pen.setFarm(farm);
        return penRepository.save(pen);
    }
    @PostMapping("/pens/{penId}/horses")
    public Horse addHorse(@PathVariable Long penId, @RequestBody Horse horse){
        Pen pen = penRepository.findById(penId).orElseThrow();
        horse.setPen(pen);
        return horseRepository.save(horse);
    }
    @GetMapping("/{farmId}/summary")
    public ResponseEntity<?> getSummary(@PathVariable Long farmId){
        if (!farmRepository.existsById(farmId)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new FarmResponse(false, "Ferma nu a fost gasita", farmId.intValue()));
        }
        Farm farm = farmRepository.findById(farmId).orElseThrow();
        FarmStatistics visitor = new FarmStatistics();
        farm.accept(visitor);
        FarmStatisticsResponse summary = new FarmStatisticsResponse(
                true,
                farm.getName(),
                visitor.getTotalPens(),
                visitor.getTotalArea(),
                visitor.getTotalHorses(),
                visitor.getAvgAge()
        );

        return ResponseEntity.ok(summary);
    }
}
