import os
import io
import json
import datetime
import urllib.request
from collections import Counter
import matplotlib.pyplot as plt
import matplotlib.patches as patches
from PIL import Image

HANDLE = "cowboy_developer"
HEADERS = {"User-Agent": "Mozilla/5.0"}
os.makedirs("assets", exist_ok=True)


def fetch_json(url):
    req = urllib.request.Request(url, headers=HEADERS)
    with urllib.request.urlopen(req, timeout=15) as response:
        return json.loads(response.read().decode("utf-8"))


def get_cf_rating_color(rating):
    if rating < 1200:
        return "#CCCCCC"  # Newbie (Gris)
    elif rating < 1400:
        return "#77FF77"  # Pupil (Verde)
    elif rating < 1600:
        return "#77DDBB"  # Specialist (Cian)
    elif rating < 1900:
        return "#AAAAFF"  # Expert (Azul)
    elif rating < 2100:
        return "#FF88FF"  # Candidate Master (Violeta)
    elif rating < 2400:
        return "#FFBB55"  # Master (Naranja)
    else:
        return "#FF7777"  # Grandmaster (Rojo)


# 1. OBTENER DATOS DE CODEFORCES
BASE_API = "https://codeforces.com" + "/api/"
info_data = fetch_json(BASE_API + "user.info?handles=" + HANDLE)
user_info = info_data["result"][0]

status_data = fetch_json(
    BASE_API + "user.status?handle=" + HANDLE + "&from=1&count=10000"
)


solved_problems = set()
tag_counts = Counter()
rating_counts = Counter()

for sub in status_data.get("result", []):
    if sub.get("verdict") == "OK":
        prob = sub.get("problem", {})
        prob_id = f"{prob.get('contestId')}-{prob.get('index')}"
        if prob_id not in solved_problems:
            solved_problems.add(prob_id)
            for tag in prob.get("tags", []):
                tag_counts[tag] += 1
            if "rating" in prob:
                rating_counts[prob["rating"]] += 1


# =========================================================
# 1. TARJETA DE PERFIL CON AVATAR (ASSETS/PROFILE-CARD.SVG)
# =========================================================
rating = user_info.get("rating", 0)
max_rating = user_info.get("maxRating", 0)
rank = user_info.get("rank", "unrated")
max_rank = user_info.get("maxRank", "unrated")
rank_color = get_cf_rating_color(rating)
max_rank_color = get_cf_rating_color(max_rating)
photo_url = user_info.get("titlePhoto", "")

if photo_url.startswith("//"):
    photo_url = "https:" + photo_url

fig_card, ax_card = plt.subplots(figsize=(7.5, 2.3), dpi=150)
fig_card.patch.set_facecolor("#0D1117")
ax_card.set_facecolor("#0D1117")
ax_card.set_xlim(0, 750)
ax_card.set_ylim(0, 230)
ax_card.axis("off")

# Borde exterior redondeado
border = patches.FancyBboxPatch(
    (4, 4), 742, 222,
    boxstyle="round,pad=0,rounding_size=14",
    linewidth=1.5,
    edgecolor="#30363D",
    facecolor="#161B22"
)
ax_card.add_patch(border)

# Encabezado y datos del usuario
ax_card.text(28, 192, "Codeforces", fontsize=11, fontweight="bold", color="#58A6FF")
ax_card.text(28, 155, HANDLE, fontsize=18, fontweight="bold", color=rank_color)
ax_card.text(28, 130, rank.capitalize(), fontsize=11, fontweight="bold", color=rank_color)

# Estadísticas inferiores
ax_card.text(28, 82, "Contest Rating", fontsize=9.5, color="#8B949E")
ax_card.text(28, 42, str(rating), fontsize=24, fontweight="bold", color="#F0F6FC")
ax_card.text(
    105, 46,
    f"(max. {max_rank}, {max_rating})",
    fontsize=10.5,
    color=max_rank_color
)

ax_card.text(360, 82, "Problems Solved", fontsize=9.5, color="#8B949E")
ax_card.text(360, 42, str(len(solved_problems)), fontsize=24, fontweight="bold", color="#F0F6FC")

# Descargar e incrustar foto de perfil a la derecha
avatar_box = patches.FancyBboxPatch(
    (565, 35), 155, 160,
    boxstyle="round,pad=0,rounding_size=8",
    linewidth=1.2,
    edgecolor="#30363D",
    facecolor="#0D1117"
)
ax_card.add_patch(avatar_box)

try:
    img_headers = {
        "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
        "Referer": "https://codeforces.com" + "/",
        "Accept": "image/avif,image/webp,image/apng,image/*,*/*;q=0.8"
    }
    req_img = urllib.request.Request(photo_url, headers=img_headers)
    with urllib.request.urlopen(req_img, timeout=15) as resp_img:
        img_bytes = resp_img.read()
    img = Image.open(io.BytesIO(img_bytes)).convert("RGB")
    ax_card.imshow(img, extent=[567, 718, 37, 193], aspect="auto", zorder=3)
except Exception as e:
    print(f"Error descargando avatar ({photo_url}): {e}")
    ax_card.text(642, 115, "No Avatar", ha="center", va="center", fontsize=9, color="#8B949E")

plt.subplots_adjust(left=0, right=1, top=1, bottom=0)
plt.savefig("assets/profile-card.svg", format="svg", bbox_inches="tight", pad_inches=0)
plt.close(fig_card)


# =========================================================
# 2. GRÁFICO CIRCULAR DE TEMAS (ASSETS/TAGS-SOLVED.SVG)
# =========================================================
sorted_tags = tag_counts.most_common()
labels = [f"{tag} : {count}" for tag, count in sorted_tags]
sizes = [count for _, count in sorted_tags]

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
plt.close(fig)


# =========================================================
# 3. GRÁFICO DE BARRAS POR DIFICULTAD (RATINGS-SOLVED.SVG)
# =========================================================
sorted_ratings = sorted(rating_counts.items())
x_ratings = [str(r) for r, _ in sorted_ratings]
y_counts = [c for _, c in sorted_ratings]
bar_colors = [get_cf_rating_color(r) for r, _ in sorted_ratings]

fig2, ax2 = plt.subplots(figsize=(9, 4.2), dpi=150)
fig2.patch.set_facecolor("white")

bars = ax2.bar(x_ratings, y_counts, color=bar_colors, edgecolor="#888888", linewidth=0.6, width=0.65)

ax2.set_title("Problem Ratings", loc="left", fontsize=14, fontweight="bold", color="#333333", pad=15)
ax2.set_ylabel("Problems Solved", fontsize=10, color="#555555")
ax2.spines["top"].set_visible(False)
ax2.spines["right"].set_visible(False)
ax2.spines["left"].set_color("#CCCCCC")
ax2.spines["bottom"].set_color("#CCCCCC")
ax2.yaxis.grid(True, linestyle="--", alpha=0.5, color="#CCCCCC")
ax2.set_axisbelow(True)
ax2.tick_params(axis="x", rotation=45 if len(x_ratings) > 10 else 0, colors="#444444", labelsize=9)
ax2.tick_params(axis="y", colors="#444444", labelsize=9)

for bar in bars:
    height = bar.get_height()
    ax2.annotate(
        f"{height}",
        xy=(bar.get_x() + bar.get_width() / 2, height),
        xytext=(0, 3),
        textcoords="offset points",
        ha="center",
        va="bottom",
        fontsize=8.5,
        fontweight="bold",
        color="#444444"
    )

if y_counts:
    ax2.set_ylim(0, max(y_counts) * 1.15)

plt.tight_layout()
plt.savefig("assets/ratings-solved.svg", format="svg", bbox_inches="tight")
plt.close(fig2)

# =========================================================
# 4. MAPA DE ACTIVIDAD MENSUAL (ASSETS/ACTIVITY-HEATMAP.SVG)
# =========================================================
daily_subs = Counter()
for sub in status_data.get("result", []):
    ts = sub.get("creationTimeSeconds")
    if ts:
        day_str = datetime.datetime.fromtimestamp(ts, tz=datetime.timezone.utc).strftime("%Y-%m-%d")
        daily_subs[day_str] += 1

today = datetime.datetime.now(datetime.timezone.utc).date()

# 1. CAMBIO: Retroceder hasta el domingo de hace 4 semanas (aprox. 30-35 días)
# Nota: Si hoy es domingo (weekday == 6), ajustamos para no sumar una semana extra innecesaria
days_since_sunday = (today.weekday() + 1) % 7
start_date = today - datetime.timedelta(days=days_since_sunday + 4 * 7)

# 2. CAMBIO: Reducir el ancho de figsize de 9.5 a 2.8 para que se vea proporcionado
fig_hm, ax_hm = plt.subplots(figsize=(2.8, 2.1), dpi=150)
fig_hm.patch.set_facecolor("#0D1117")
ax_hm.set_facecolor("#0D1117")

def get_heat_color(count):
    if count == 0:
        return "#161B22"  # Sin actividad
    elif count == 1:
        return "#0E4429"  # Verde muy oscuro
    elif count <= 3:
        return "#006D32"  # Verde medio
    elif count <= 6:
        return "#26A641"  # Verde brillante
    else:
        return "#39D353"  # Verde neón (racha alta)

total_month_subs = 0
current_date = start_date
col = 0
month_labels = {}

while current_date <= today:
    row = (current_date.weekday() + 1) % 7  # Domingo = 0, Sábado = 6
    
    # 3. CAMBIO: Mostrar el nombre del mes en la primera columna o al cambiar de mes
    if col == 0 and row == 0:
        month_labels[col] = current_date.strftime("%b")
    elif current_date.day == 1:
        month_labels[col] = current_date.strftime("%b")

    day_key = current_date.strftime("%Y-%m-%d")
    count = daily_subs.get(day_key, 0)
    total_month_subs += count

    rect = patches.FancyBboxPatch(
        (col * 14, (6 - row) * 14), 10.5, 10.5,
        boxstyle="round,pad=0,rounding_size=2",
        linewidth=0.5,
        edgecolor="#21262D",
        facecolor=get_heat_color(count)
    )
    ax_hm.add_patch(rect)

    if row == 6:
        col += 1
    current_date += datetime.timedelta(days=1)

# Etiquetas de meses arriba y días a la izquierda
for c, m_name in month_labels.items():
    ax_hm.text(c * 14, 7 * 14 + 4, m_name, fontsize=7.5, color="#8B949E")

for r, d_name in [(1, "Mon"), (3, "Wed"), (5, "Fri")]:
    ax_hm.text(-28, (6 - r) * 14 + 2, d_name, fontsize=7.5, color="#8B949E")

ax_hm.set_xlim(-32, (col + 1) * 14)
ax_hm.set_ylim(-8, 7 * 14 + 22)
ax_hm.axis("off")

# 4. CAMBIO: Actualizar el texto del título
ax_hm.set_title(
    f"Actividad en el último mes ({total_month_subs} envíos)",
    loc="left",
    fontsize=10,
    fontweight="bold",
    color="#F0F6FC",
    pad=8
)

plt.tight_layout()
plt.savefig("assets/activity-heatmap.svg", format="svg", bbox_inches="tight", facecolor="#0D1117")
plt.close(fig_hm)

