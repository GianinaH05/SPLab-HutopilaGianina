package farm.dto;

public class FarmStatisticsResponse {
    private boolean success;
    private String numeleFermei;
    private int tarcuriTotale;
    private int ariatotala;
    private int caiitotali;
    private double varstaMedie;
    public FarmStatisticsResponse(boolean success, String numeleFermei, int tarcuriTotale, int ariatotala, int caiitotali, double varstaMedie){
        this.success = success;
        this.numeleFermei = numeleFermei;
        this.tarcuriTotale = tarcuriTotale;
        this.ariatotala = ariatotala;
        this.caiitotali = caiitotali;
        this.varstaMedie = varstaMedie;
    }

    public boolean isSuccess() {
        return success;
    }

    public double getVarstaMedie() {
        return varstaMedie;
    }

    public int getAriatotala() {
        return ariatotala;
    }

    public int getCaiitotali() {
        return caiitotali;
    }

    public int getTarcuriTotale() {
        return tarcuriTotale;
    }

    public String getNumeleFermei() {
        return numeleFermei;
    }
}
