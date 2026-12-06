import urllib.request
import json
from collections import Counter
import matplotlib.pyplot as plt
import matplotlib.colors as mcolors

HANDLE = "cowboy_developer"
URL = "https://codeforces.com" + "/api/user.status?handle=" + HANDLE + "&from=1&count=10000"

req = urllib.request.urlopen(URL)
data = json.loads(req.read().decode("utf-8"))

solved_problems = set()
tag_counts = Counter()

for sub in data.get("result", []):
    if sub.get("verdict") == "OK":
        prob = sub.get("problem", {})
        # Usamos nombre + index por si un problema aparece en Div1 y Div2
        prob_id = f"{prob.get('contestId')}-{prob.get('index')}"
        if prob_id not in solved_problems:
            solved_problems.add(prob_id)
            for tag in prob.get("tags", []):
                tag_counts[tag] += 1

sorted_tags = tag_counts.most_common()
labels = [f"{tag} : {count}" for tag, count in sorted_tags]
sizes = [count for _, count in sorted_tags]

# Paleta de colores suaves estilo CF Analytics (sin tonos neón)
base_colors = [
    "#f28e2b", "#e15759", "#76b7b2", "#59a14f", "#edc948",
    "#b07aa1", "#ff9da7", "#9c755f", "#bab0ac", "#4e79a7",
    "#8cd17d", "#f1ce63", "#86bcb6", "#ffbe7d", "#d37295",
    "#fabfd2", "#b6992d", "#499894", "#e17c05", "#cc503e",
    "#94346e", "#6f4070", "#994e95", "#666666", "#7f7f7f"
]
colors = [base_colors[i % len(base_colors)] for i in range(len(sizes))]

fig, ax = plt.subplots(figsize=(9, 4.8), dpi=150)
fig.patch.set_facecolor("white")

wedges, _ = ax.pie(
    sizes,
    colors=colors,
    startangle=90,
    counterclock=False,
    wedgeprops=dict(width=0.42, edgecolor="white", linewidth=1.2)
)

ax.set_title("Tags Solved", loc="left", fontsize=14, fontweight="bold", color="#333333", pad=12)

# Leyenda en 2 columnas para que quepan todos los temas sin cortarse
ax.legend(
    wedges,
    labels,
    loc="center left",
    bbox_to_anchor=(0.95, 0.5),
    ncol=2 if len(labels) > 16 else 1,
    frameon=False,
    fontsize=8.5,
    labelcolor="#444444"
)

plt.tight_layout()
plt.savefig("assets/tags-solved.svg", format="svg", bbox_inches="tight")
