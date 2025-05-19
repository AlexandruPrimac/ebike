/* global Chart, TEST_ID */

/**
 * Query the backend for the current UI state.
 * @returns {Promise<{metrics:string[], data:Object[], norm:boolean}>}
 */
async function loadMetrics() {
    const metrics = [...document.querySelectorAll(".metric-chk:checked")]
        .map(cb => cb.dataset.metric);
    const interval  = document.getElementById("bucket-select").value;   // PT1S / PT10S …
    const norm      = document.getElementById("norm-btn").dataset.mode === "norm";

    const params = new URLSearchParams({
        interval,
        normalised: norm
    });
    if (metrics.length) params.set("metrics", metrics.join(","));

    const url   = `/api/tests/${TEST_ID}/measurements?${params.toString()}`;
    const data  = await fetch(url).then(r => r.json());

    return { metrics, data, norm };
}

/** Build one Chart JS dataset per metric. */
function buildDatasets(metrics, data, norm) {
    return metrics.map((m, i) => ({
        label: m,
        data: data.map(d => ({
            x: new Date(d.ts),          // ISO → Date for luxon adapter
            y: d.values[m]
        })),
        yAxisID: norm ? "y" : `y${i}`,  // separate axes in raw mode
        pointRadius: 0,
        tension: 0.15
    }));
}

/** (Re)create the chart in the given canvas-context. */
function rebuildChart(ctx, metrics, data, norm) {
    if (window.measureChart) window.measureChart.destroy();

    /* One common Y-axis in normalised mode, otherwise up to four. */
    const axes = norm
        ? { y: { type: "linear", position: "left", title: { text: "normalised", display: true } } }
        : Object.fromEntries(metrics.map((m, i) => [
            `y${i}`,
            {
                type: "linear",
                position: i % 2 ? "right" : "left",
                title: { text: m, display: true },
                grid:  { drawOnChartArea: i === 0 }         // grid only on first axis
            }
        ]));

    window.measureChart = new Chart(ctx, {
        type: "line",
        data: { datasets: buildDatasets(metrics, data, norm) },
        options: {
            responsive: true,
            interaction: { mode: "nearest", axis: "x", intersect: false },
            scales: {
                x: { type: "time", time: { tooltipFormat: "HH:mm:ss" } },
                ...axes
            },
            plugins: { legend: { display: true } }
        }
    });
}

/** Pull data from server and redraw chart. */
async function refresh() {
    const { metrics, data, norm } = await loadMetrics();

    const ctx = document.getElementById("measure-chart").getContext("2d");
    rebuildChart(ctx, metrics, data, norm);
}

/* ---------- bootstrap ---------- */
document.addEventListener("DOMContentLoaded", () => {
    /* Re-draw whenever a control changes. */
    document.querySelectorAll(".metric-chk, .form-select")
        .forEach(el => el.addEventListener("change", refresh));

    const normBtn = document.getElementById("norm-btn");
    normBtn.dataset.mode = "raw";
    normBtn.addEventListener("click", () => {
        normBtn.dataset.mode = normBtn.dataset.mode === "raw" ? "norm" : "raw";
        normBtn.textContent  = normBtn.dataset.mode === "raw"
            ? "Raw ▸ Normalised"
            : "Normalised ▸ Raw";
        refresh();
    });

    /* Re-draw on window resize so axes re-scale cleanly. */
    window.addEventListener("resize", () => window.measureChart?.resize());

    refresh();   // first render
});
