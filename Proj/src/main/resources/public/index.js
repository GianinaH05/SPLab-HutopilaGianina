const API_BASE = "http://localhost:8080/api/farms";

const statusBanner = document.getElementById("status-banner");
const penFarmSelect = document.getElementById("pen-farm-select");
const horsePenSelect = document.getElementById("horse-pen-select");
const summaryFarmSelect = document.getElementById("summary-farm-select");
const summaryResult = document.getElementById("summary-result");
const farmTree = document.getElementById("farm-tree");

function showStatus(message, isSuccess = true) {
    statusBanner.textContent = message;
    statusBanner.className = isSuccess ? "success" : "error";
    statusBanner.hidden = false;
    setTimeout(() => {
        statusBanner.hidden = true;
    }, 4000);
}

async function loadFarms() {
    try {
        const res = await fetch(API_BASE);
        const payload = await res.json();
        const farms = Array.isArray(payload) ? payload : (payload.data || []);
        populateSelects(farms);
        renderTree(farms);
    } catch (err) {
        showStatus("Failed to load farms from server.", false);
        console.error(err);
    }
}

function populateSelects(farms) {
    penFarmSelect.innerHTML = "";
    summaryFarmSelect.innerHTML = "";
    horsePenSelect.innerHTML = "";

    if (farms.length === 0) {
        penFarmSelect.innerHTML = `<option value="">No farms available</option>`;
        summaryFarmSelect.innerHTML = `<option value="">No farms available</option>`;
        horsePenSelect.innerHTML = `<option value="">No pens available</option>`;
        return;
    }

    farms.forEach(farm => {
        const farmLabel = `${farm.name} (ID: ${farm.id})`;
        penFarmSelect.add(new Option(farmLabel, farm.id));
        summaryFarmSelect.add(new Option(farmLabel, farm.id));

        (farm.pens || []).forEach(pen => {
            const penLabel = `${farm.name} -> Pen #${pen.id} (${pen.meters} m²)`;
            horsePenSelect.add(new Option(penLabel, pen.id));
        });
    });

    if (horsePenSelect.options.length === 0) {
        horsePenSelect.innerHTML = `<option value="">No pens available</option>`;
    }
}

function renderTree(farms) {
    if (farms.length === 0) {
        farmTree.innerHTML = `<article><p>No farms added yet.</p></article>`;
        return;
    }

    farmTree.innerHTML = farms.map(farm => {
        const pens = farm.pens || [];
        const pensHtml = pens.length === 0
            ? `<p><em>No pens in this farm.</em></p>`
            : pens.map(pen => {
                const horses = pen.horses || [];
                const horsesHtml = horses.length === 0
                    ? `<p><small>No horses in this pen.</small></p>`
                    : horses.map(horse => {
                        const photoUrl = horse.photo && horse.photo.url ? horse.photo.url.trim() : "";
                        const isUrl = /^https?:\/\/|^data:image\//i.test(photoUrl);
                        const imgTag = photoUrl
                            ? (isUrl
                                ? `<img src="${photoUrl}" alt="${horse.name}" onerror="this.outerHTML='<span>${photoUrl}</span>'">`
                                : `<span class="photo-text">${photoUrl}</span>`)
                            : "";
                        return `
                            <div class="horse-card">
                                ${imgTag}
                                <div>
                                    <strong>${horse.name}</strong> (${horse.breed})<br>
                                    <small>Age: ${horse.age} yrs | Sport: ${horse.sport}</small>
                                </div>
                            </div>
                        `;
                    }).join("");

                return `
                    <div class="pen-node">
                        <strong>Pen #${pen.id}</strong> — ${pen.meters} m² (${horses.length} horses)
                        ${horsesHtml}
                    </div>
                `;
            }).join("");

        return `
            <article>
                <details open>
                    <summary><strong>Farm: ${farm.name}</strong> (${pens.length} pens)</summary>
                    <div style="margin-top: 0.75rem;">
                        ${pensHtml}
                    </div>
                </details>
            </article>
        `;
    }).join("");
}

document.getElementById("farm-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const name = document.getElementById("farm-name").value.trim();

    const res = await fetch(API_BASE, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name })
    });
    const data = await res.json();

    if (res.ok && data.success !== false) {
        showStatus(data.message || `Farm "${name}" created!`, true);
        e.target.reset();
        await loadFarms();
    } else {
        showStatus(data.message || "Error creating farm.", false);
    }
});

document.getElementById("pen-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const farmId = penFarmSelect.value;
    const meters = parseInt(document.getElementById("pen-meters").value, 10);

    if (!farmId) {
        showStatus("Create a farm first.", false);
        return;
    }

    const res = await fetch(`${API_BASE}/${farmId}/pens`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ meters })
    });
    const data = await res.json();

    if (res.ok && data.success !== false) {
        showStatus(data.message || "Pen added!", true);
        e.target.reset();
        await loadFarms();
    } else {
        showStatus(data.message || "Error adding pen.", false);
    }
});

document.getElementById("horse-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const penId = horsePenSelect.value;
    if (!penId) {
        showStatus("Create a pen first.", false);
        return;
    }

    const photoUrl = document.getElementById("horse-photo").value.trim();
    const horsePayload = {
        name: document.getElementById("horse-name").value.trim(),
        breed: document.getElementById("horse-breed").value.trim(),
        age: parseInt(document.getElementById("horse-age").value, 10),
        sport: document.getElementById("horse-sport").value.trim(),
        photo: photoUrl ? { url: photoUrl } : null
    };

    const res = await fetch(`${API_BASE}/pens/${penId}/horses`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(horsePayload)
    });
    const data = await res.json();

    if (res.ok && data.success !== false) {
        showStatus(data.message || `Horse "${horsePayload.name}" added!`, true);
        e.target.reset();
        await loadFarms();
    } else {
        showStatus(data.message || "Error adding horse.", false);
    }
});

document.getElementById("load-summary-btn").addEventListener("click", async () => {
    const farmId = summaryFarmSelect.value;
    if (!farmId) {
        showStatus("Select a farm first.", false);
        return;
    }

    const res = await fetch(`${API_BASE}/${farmId}/summary`);
    const data = await res.json();

    if (!res.ok || data.success === false) {
        showStatus(data.message || "Could not load summary.", false);
        summaryResult.innerHTML = "";
        return;
    }

    const avgAge = Number(data.varstaMedie ?? data.averageHorseAge ?? 0).toFixed(1);
    summaryResult.innerHTML = `
        <div class="stat-box"><span>Farm</span><strong>${data.numeleFermei ?? data.farmName}</strong></div>
        <div class="stat-box"><span>Total Pens</span><strong>${data.tarcuriTotale ?? data.totalPens}</strong></div>
        <div class="stat-box"><span>Total Area</span><strong>${data.ariatotala ?? data.totalAreaMeters} m²</strong></div>
        <div class="stat-box"><span>Total Horses</span><strong>${data.caiitotali ?? data.totalHorses}</strong></div>
        <div class="stat-box"><span>Average Age</span><strong>${avgAge} yrs</strong></div>
    `;
});

document.getElementById("refresh-btn").addEventListener("click", loadFarms);

loadFarms();