/* global Chart, TEST_ID */

// Register Luxon adapter if using CDN
if (typeof Chart !== "undefined" && window.luxon) {
    try {
        Chart.register(window['chartjs-adapter-luxon']);
    } catch (e) {
        console.warn("Luxon adapter registration failed or already registered:", e);
    }
}

/**
 * Query the backend for the current UI state.
 * @returns {Promise<{metrics:string[], data:Object[], norm:boolean}>}
 */
async function loadMetrics() {
    const metrics = [...document.querySelectorAll(".metric-chk:checked")]
        .map(cb => cb.dataset.metric);
    const interval = document.getElementById("bucket-select").value;
    const norm = document.getElementById("norm-btn").dataset.mode === "norm";

    const params = new URLSearchParams({
        interval,
        normalised: norm
    });
    if (metrics.length) params.set("metrics", metrics.join(","));

    const url = `/api/tests/${TEST_ID}/measurements?${params.toString()}`;
    try {
        const response = await fetch(url);
        if (!response.ok) throw new Error(`HTTP ${response.status}`);
        const data = await response.json();
        return { metrics, data, norm };
    } catch (err) {
        console.error("Failed to fetch chart data:", err);
        return { metrics, data: [], norm };
    }
}

/** Build one Chart.js dataset per metric. */
function buildDatasets(metrics, data, norm) {
    return metrics.map((m, i) => ({
        label: m,
        data: data.map(d => ({
            x: new Date(d.ts),
            y: d.values[m]
        })),
        yAxisID: norm ? "y" : `y${i}`,
        pointRadius: 0,
        tension: 0.15
    }));
}

/** (Re)create the chart in the given canvas-context. */
function rebuildChart(ctx, metrics, data, norm) {
    if (window.measureChart) {
        try {
            window.measureChart.destroy();
            window.measureChart = null;
        } catch (e) {
            console.warn("Chart destroy failed:", e);
        }
    }

    // Delay slightly to avoid "canvas already in use" errors
    setTimeout(() => {
        try {
            const axes = norm
                ? {
                    y: {
                        type: "linear",
                        position: "left",
                        title: { text: "normalised", display: true }
                    }
                }
                : Object.fromEntries(
                    metrics.map((m, i) => [
                        `y${i}`,
                        {
                            type: "linear",
                            position: i % 2 ? "right" : "left",
                            title: { text: m, display: true },
                            grid: { drawOnChartArea: i === 0 }
                        }
                    ])
                );

            window.measureChart = new Chart(ctx, {
                type: "line",
                data: { datasets: buildDatasets(metrics, data, norm) },
                options: {
                    responsive: true,
                    interaction: { mode: "nearest", axis: "x", intersect: false },
                    scales: {
                        x: {
                            type: "time",
                            time: { tooltipFormat: "HH:mm:ss" },
                            title: { display: true, text: "Time" }
                        },
                        ...axes
                    },
                    plugins: {
                        legend: { display: true },
                        tooltip: { mode: 'index', intersect: false }
                    }
                }
            });
        } catch (err) {
            console.error("Chart rendering failed:", err);
        }
    }, 10);
}

/** Pull data from server and redraw chart. */
async function refresh() {
    const { metrics, data, norm } = await loadMetrics();

    const canvas = document.getElementById("measure-chart");
    if (!canvas) {
        console.warn("Canvas element #measure-chart not found.");
        return;
    }
    const ctx = canvas.getContext("2d");
    rebuildChart(ctx, metrics, data, norm);
}

/* ---------- bootstrap ---------- */
document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".metric-chk, .form-select")
        .forEach(el => el.addEventListener("change", refresh));

    const normBtn = document.getElementById("norm-btn");
    normBtn.dataset.mode = "raw";
    normBtn.addEventListener("click", () => {
        normBtn.dataset.mode = normBtn.dataset.mode === "raw" ? "norm" : "raw";
        normBtn.textContent = normBtn.dataset.mode === "raw"
            ? "Raw ▸ Normalised"
            : "Normalised ▸ Raw";
        refresh();
    });

    window.addEventListener("resize", () => window.measureChart?.resize());

    refresh(); // Initial render
});
