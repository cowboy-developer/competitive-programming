# Apuntes de Programación Competitiva (C++) — Patrones y Optimización

Notas clave extraídas de práctica en Codeforces enfocadas en escribir código más limpio, moderno y rápido.

---

## 1. Aritmética Modular (`%`) para Patrones Cíclicos

Cuando un problema describe elementos agrupados en bloques repetitivos de tamaño fijo $K$, evita escribir múltiples condiciones manuales (`x != 2 && x != 5 && x != 8...`). Usa el operador módulo (`% K`) para detectar la posición relativa dentro de cada ciclo.

### ¿Cómo plantearlo?
1. Identifica el tamaño del ciclo ($K$).
2. Calcula `x % K` para los primeros elementos y observa qué residuo corresponde a cada tipo.

### Ejemplo práctico (Bloques de 3: `[Blanco, Azul, Blanco]`)
* **Posiciones:** `1` (residuo `1`), `2` (residuo `2`), `3` (residuo `0`), `4` (residuo `1`), `5` (residuo `2`)...
* **Regla:** Todos los casilleros azules están en medio del bloque, por lo que cumplen `x % 3 == 2`.

```cpp
// ❌ Evitar: Propenso a errores de dedo y limitado a un rango fijo
if (x != 2 && x != 5 && x != 8 && x != 11 && x != 14) { ... }

// ✅ Ideal: Funciona para cualquier límite (incluso hasta 10^18)
if (x % 3 != 2) {
    ans = min(ans, x);
}
```

> **Tip extra:** Si los índices empiezan en `1` y quieres que el residuo vaya de `0` a `K - 1`, usa `(x - 1) % K`.

---

## 2. Funciones Lambda Modernas en C++

Una **función lambda** es una función anónima que declaras "al vuelo" dentro de `solve()`. Evita tener que crear funciones globales fuera del `main` y pasar decenas de parámetros.

### Anatomía básica
```cpp
auto nombre = [&](parametros) {
    // lógica
    return resultado;
};
```
* `[&]`: **Cláusula de captura.** Permite que la lambda lea y modifique cualquier variable local de `solve()` (como arreglos `a`, `h`, `n`, etc.) sin pasarlas como argumentos.
* `[]`: No captura variables externas (ideal para funciones puras o comparadores simples).

### 3 usos imprescindibles en Programación Competitiva

#### A. Auxiliar local (reemplaza `if` repetitivos)
```cpp
auto esHorizontal = [](char c) {
    return c == 'L' || c == 'R';
};

if (esHorizontal(s[i]) == esHorizontal(s[i - 1])) { ... }
```

#### B. Comparador personalizado en `std::sort`
Útil cuando ordenas índices basándote en los valores de otro arreglo (ej. ordenar nodos por su altura `h`).
```cpp
// Ordena los nodos de 'adj[v]' de menor a mayor según su altura en 'h'
sort(adj[v].begin(), adj[v].end(), [&](int a, int b) {
    return h[a] < h[b];
});
```

#### C. Búsqueda con algoritmos de la STL (`find_if`, `count_if`)
```cpp
// Busca el primer par cuyo valor (.first) sea mayor o igual a 'prev'
auto it = find_if(opts.begin(), opts.end(), [&](const auto& p) {
    return p.first >= prev;
});

if (it != opts.end()) {
    prev = it->first; // Elemento encontrado
}
```

---

## 3. Limpieza Parcial y Rápida de Matrices (`memset`)

En problemas con múltiples casos de prueba ($t \le 10^4$) que usan una matriz global (`int dp[1005][1005]`), reiniciar toda la matriz en cada caso provoca **Time Limit Exceeded (TLE)** ($10^4 \times 10^6 = 10^{10}$ operaciones).

### Estrategia en 2 pasos
1. **Rastrea los límites reales usados** en el caso de prueba actual (`max_x` y `max_y`).
2. **Limpia únicamente ese subrectángulo** al terminar `solve()`.

### Dos formas de limpiar solo lo usado

#### Opción 1: Con `memset` por fila (Máxima velocidad)
`memset` limpia bloques contiguos de memoria a nivel de CPU mucho más rápido que un ciclo celda por celda. Como cada fila `dp[i]` es un arreglo continuo, limpiamos solo las columnas `0..max_y`:

```cpp
constexpr int MAXN = 1005;
int dp[MAXN][MAXN]; // Se inicializa en 0 automáticamente por ser global

void solve() {
    int n;
    cin >> n;

    int max_x = 0, max_y = 0;
    for (int i = 0; i < n; ++i) {
        int x, y;
        cin >> x >> y;
        dp[x][y]++;
        max_x = max(max_x, x);
        max_y = max(max_y, y);
    }

    // ... Lógica del problema usando índices 1..max_x y 1..max_y ...

    // Limpieza rápida: solo borra las filas y columnas tocadas
    for (int i = 1; i <= max_x; ++i) {
        memset(dp[i], 0, (max_y + 1) * sizeof(int));
    }
}
```

#### Opción 2: Con doble `for` acotado (Fácil de recordar)
Si prefieres no calcular `sizeof(int)`, un doble ciclo acotado a `max_x` y `max_y` es igual de seguro en complejidad $O(\max X \cdot \max Y)$:

```cpp
for (int i = 1; i <= max_x; ++i) {
    for (int j = 1; j <= max_y; ++j) {
        dp[i][j] = 0;
    }
}
```

> **Advertencia sobre `memset`:** Solo úsalo para inicializar arreglos en **`0`** o **`-1`** (porque trabaja byte por byte). Para cualquier otro valor (como `INF`), usa `std::fill` o bucles `for`.
