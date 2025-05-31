/* global Chart, TEST_ID */

/*  (the UMD bundle self-registers the Luxon adapter – no manual call) */

/* ---------- data fetch ------------------------------------------------- */
async function loadMetrics() {
    const metrics  = [...document.querySelectorAll(".metric-chk:checked")]
        .map(cb => cb.dataset.metric);
    const interval = document.getElementById("bucket-select").value;
    const norm     = document.getElementById("norm-btn").dataset.mode === "norm";

    const params = new URLSearchParams({ interval, normalised: norm });
    if (metrics.length) params.set("metrics", metrics.join(","));

    try {
        const res  = await fetch(`/api/tests/${TEST_ID}/measurements?${params}`);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        return { metrics, data, norm };
    } catch (e) {
        console.error("Failed to fetch chart data:", e);
        return { metrics, data: [], norm };
    }
}

/* ---------- chart helpers --------------------------------------------- */
function buildDatasets(metrics, data, norm) {
    const palette = ["#2196f3", "#e91e63", "#ff9800", "#ffc107"];
    return metrics.map((m, i) => ({
        label: m,
        data: data.map(d => ({ x: d.ts, y: d.values[m] })),
        borderColor: palette[i % palette.length],
        backgroundColor: palette[i % palette.length],
        yAxisID: norm ? "y" : `y${i}`,
        tension: 0.3,
        pointRadius: 0
    }));
}

function rebuildChart(ctx, metrics, data, norm) {
    if (window.measureChart) {
        window.measureChart.destroy();
        window.measureChart = null;
    }

    const axes = norm
        ? {
            y: {
                type: "linear",
                position: "left",
                min: 0,
                max: 1,
                title: { display: true, text: "Normalized Value" }
            }
        }
        : Object.fromEntries(metrics.map((m, i) => [
            `y${i}`, {
                type: "linear",
                position: i % 2 ? "right" : "left",
                title: { display: true, text: m },
                grid:  { drawOnChartArea: i === 0 }
            }
        ]));

    window.measureChart = new Chart(ctx, {
        type: "line",
        data: { datasets: buildDatasets(metrics, data, norm) },
        options: {
            responsive: true,
            interaction: { mode: "nearest", axis: "x", intersect: false },
            plugins: {
                legend: { position: 'bottom' }
            },
            scales: {
                x: {
                    type: "time",
                    time: {
                        tooltipFormat: 'HH:mm:ss',
                        displayFormats: {
                            second: 'HH:mm:ss',
                            minute: 'HH:mm',
                            hour: 'HH:mm'
                        }
                    },
                    title: { display: true, text: "Time" }
                },
                ...axes
            }
        }
    });
}


/* ---------- refresh & bootstrap --------------------------------------- */
async function refresh() {
    const { metrics, data, norm } = await loadMetrics();
    const canvas = document.getElementById("measure-chart");
    if (!canvas) return;
    rebuildChart(canvas.getContext("2d"), metrics, data, norm);
}

document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".metric-chk, .form-select")
        .forEach(el => el.addEventListener("change", refresh));

    const btn = document.getElementById("norm-btn");
    btn.dataset.mode = "raw";
    btn.addEventListener("click", () => {
        btn.dataset.mode = btn.dataset.mode === "raw" ? "norm" : "raw";
        btn.textContent  = btn.dataset.mode === "raw"
            ? "Raw ▸ Normalised"
            : "Normalised ▸ Raw";
        refresh();
    });

    window.addEventListener("resize", () => window.measureChart?.resize());
    refresh();
});
