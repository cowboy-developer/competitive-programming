# 🚀 Codeforces Solutions

[![Codeforces](https://img.shields.io/badge/Codeforces-cowboy__developer-1F8ACB?style=for-the-badge&logo=codeforces&logoColor=white)](https://codeforces.com/profile/cowboy_developer)
[![Language](https://img.shields.io/badge/Language-Java%20%7C%20C%2B%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://github.com/cowboy-developer)

Repositorio con mis soluciones a problemas de programación competitiva en **Codeforces**, desarrolladas principalmente en **Java** y **C++**.

---

## 📊 Estadísticas y Actividad

### Perfil y Mapa de Actividad (CP Insights)
[![Codeforces Profile](assets/profile-card.svg)](https://codeforces.com/profile/cowboy_developer)

[![Activity Heatmap](assets/activity-heatmap.svg)](https://codeforces.com/profile/cowboy_developer)

### Tarjeta de Rendimiento
[![Codeforces Stats](https://codeforces-readme-stats.vercel.app/api/card?username=cowboy_developer&theme=tokyonight&disable_animations=false&show_icons=true&force_username=true)](https://codeforces.com/profile/cowboy_developer)

### Distribución por Dificultad (Problem Ratings)
![Problem Ratings](assets/ratings-solved.svg)

### Distribución de Temas Resueltos
![Tags Solved](assets/tags-solved.svg)

---

## 🏷️ Guía de Etiquetas (Problem Tags) Nota: un problema puede tener varias etiquetas

Descripción de las categorías algorítmicas que aparecen en el gráfico circular de problemas resueltos:

| Etiqueta (Tag) | Descripción |
| :--- | :--- |
| **`implementation`** | Problemas centrados en traducir reglas o simulaciones paso a paso a código sin requerir algoritmos avanzados. |
| **`math`** | Ejercicios basados en aritmética, álgebra, propiedades numéricas, paridad o fórmulas matemáticas directas. |
| **`greedy`** | Algoritmos voraces donde tomar la mejor decisión local en cada paso conduce a la solución óptima global. |
| **`brute force`** | Búsqueda exhaustiva probando todas las combinaciones o casos posibles dentro de los límites de tiempo. |
| **`constructive algorithms`** | Problemas donde se debe construir explícitamente un arreglo, cadena o estructura que cumpla ciertas condiciones. |
| **`sortings`** | Ejercicios cuya clave consiste en ordenar datos bajo algún criterio específico para simplificar el análisis. |
| **`strings`** | Manipulación, búsqueda de patrones, subcadenas, palíndromos y procesamiento de texto. |
| **`data structures`** | Uso eficiente de estructuras como pilas, colas, mapas, conjuntos (`Set`/`Map`), árboles de segmentos, Fenwick trees, etc. |
| **`binary search`** | Búsqueda binaria sobre arreglos ordenados o sobre el espacio de respuestas (*binary search on the answer*). |
| **`dp`** | Programación dinámica: dividir un problema en subproblemas superpuestos guardando resultados previos para evitar recálculos. |
| **`number theory`** | Teoría de números: números primos, divisibilidad, MCD/MCM, aritmética modular y factorización. |
| **`two pointers`** | Técnica de dos índices que recorren un arreglo o cadena simultáneamente para optimizar búsquedas en $O(n)$. |
| **`graphs`** | Modelado de redes con nodos y aristas, conectividad, componentes conexas, ciclos y ordenamiento topológico. |
| **`dfs and similar`** | Recorridos en profundidad (DFS), búsqueda en anchura (BFS) y exploración recursiva de estados o grafos. |
| **`trees`** | Grafos acíclicos conexos; incluye recorridos, ancestros (LCA), diámetros y programación dinámica en árboles. |
| **`shortest paths`** | Cálculo de rutas mínimas en grafos ponderados o no ponderados (Dijkstra, Bellman-Ford, Floyd-Warshall, BFS). |
| **`bitmasks`** | Manipulación de bits (`AND`, `OR`, `XOR`, desplazamientos) para optimizar operaciones o representar subconjuntos. |
| **`combinatorics`** | Conteo de configuraciones, permutaciones, combinaciones, coeficientes binomiales y principios de inclusión-exclusión. |
| **`probabilities`** | Cálculo de probabilidades, valores esperados y procesos estocásticos. |
| **`geometry`** | Cálculos con puntos, rectas, polígonos, áreas, distancias, envolvente convexa y productos cruz/punto. |
| **`divide and conquer`** | Dividir un problema en subproblemas independientes más pequeños, resolverlos y combinar sus resultados. |
| **`hashing`** | Uso de funciones hash para comparar cadenas, subarreglos o estructuras complejas en tiempo constante. |
| **`games`** | Teoría de juegos combinatorios (Nim, Grundy) donde dos jugadores juegan de forma óptima por turnos. |
| **`matrices`** | Operaciones con matrices, exponenciación binaria de matrices y resolución de recurrencias lineales. |
| **`flows`** | Redes de flujo máximo, corte mínimo y emparejamiento bipartito (*bipartite matching*). |
| **`interactive`** | Problemas donde el programa interactúa en tiempo real con el juez mediante consultas (*queries*) y respuestas. |

---

## 📂 Estructura del repositorio

El proyecto está dividido en dos secciones principales según mi método de práctica:

* **`by-rating/`**: Problemas resueltos de forma individual para dominar distintos niveles de dificultad (`0800`, `1000`, `1200`, `1400`, etc.).
* **`contests/`**: Problemas resueltos durante competencias oficiales o virtuales, agrupados por ronda.

```text
.
├── .github/
│   └── workflows/
│       └── update-tags.yml
├── assets/
│   └── tags-solved.svg
├── by-rating/
│   ├── 1000/
│   ├── 1200/
│   ├── 1300/
│   └── 1400/
├── contests/
│   └── Round_XXX_DivX/
├── scripts/
│   └── generate_tags_chart.py
├── .gitignore
└── README.md
```

---

## 🛠️ Entorno de desarrollo

* **Lenguajes:** Java, C++
* **Editor:** Visual Studio Code + extensión *Competitive Programming Helper (CPH)*
* **Automatización:** GitHub Actions + Python (`matplotlib`) para actualizar diariamente el gráfico de temas resueltos.

---

## 📌 Convención de nombres

* **En `by-rating/`:** `ID_NombreDelProblema.java` o `.cpp` (ej. `A_Clock_Conversion.java`).
* **En `contests/`:** `LetraDelProblema.java` o `.cpp` dentro de la carpeta del contest (ej. `A.java`, `B.java`).
* Cada archivo incluye en su primera línea un comentario con el enlace directo al enunciado en Codeforces.

