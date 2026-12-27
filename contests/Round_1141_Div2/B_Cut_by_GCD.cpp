#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

ll mejorCandidato(ll n, ll g) {
    ll mejor = LLONG_MAX;
    for(ll d=2; d*d <= n; ++d){//Encontrar cada factor primo de n (aP)
        if(n%d == 0){//Si se cumple entonces es factor primo
            ll c = d;//Potencia 1
            while(g%c == 0)//Mientras siga siendo divisible por c, todavía tiene esa potencia de d adentro (habría empate). Así que multiplicaos c por d hasta que g%c != 0 y ahí es donde se rompe el empate.
                c *= d;
            
            mejor = min(mejor, c);
            
            while(n%d == 0)//Garantizar que ningún múltiplo compuesto de d (como d^2, 2d, etc.) vuelva a dividir a n más adelante.
                n /= d;
        }
    }

    if(n>1){
        ll c = n;
        while(g%c == 0)
            c *= n;

        mejor = min(mejor, c);
    }
    return mejor;
}

void solve(){
    ll a, b;
    cin >> a >> b;

    if(a==b){//Es la misma operación
        cout << -1 << '\n';
        return;
    }

    ll g = gcd(a, b);
    ll aP = a / g;
    ll bP = b / g;

    ll ans = LLONG_MAX;
    if(aP > 1) 
        ans = min(ans, mejorCandidato(aP, g));
    if(bP > 1) 
        ans = min(ans, mejorCandidato(bP, g));

    cout << ans << '\n';
}


int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}

/*
• El while #1 (while (g % c == 0) c *= d;):
	• Propósito: Calcula la potencia mínima \(d^{k}\) que NO divide a \(g\).
	• Por qué funciona: Como \(g\) tiene el exponente \(\min(x_i, y_i)\) del primo \(d\), ir multiplicando \(c\) por \(d\) hasta que g % c != 0 encuentra exactamente \(d^{\min (x_{i},y_{i})+1}\). En ese punto, el número que tenía el exponente menor se queda atrás en el MCD, mientras que el número que tenía el exponente mayor sí logra cubrir esa potencia, rompiendo el empate.
• El while #2 (while (n % d == 0) n /= d;):
	• Propósito: Extraer por completo el factor primo \(d\) de n (calcular su multiplicidad y eliminarla).
	• Doble beneficio:
		1. Garantiza primalidad: Al eliminar todos los factores de \(d\) (por ejemplo, todos los \(2\)), ningún múltiplo compuesto de \(d\) (como \(4, 6, 8...\)) volverá a dividir a n. Por eso no necesitas un arreglo de primos ni una Criba de Eratóstenes; cada divisor d que entre al if será 100% seguro un número primo.
		2. Acelera el ciclo for: Como n se reduce drásticamente en cada división, la condición d * d <= n termina mucho antes de \(\sqrt{n_{\text{inicial}}}\).
• El bloque if (n > 1) después del for:
	• Propósito: Procesar el único factor primo mayor a \(\sqrt{n}\) (si existe).
	• Por qué ocurre: Un número \(n\) no puede tener dos factores primos distintos \(p_1 > \sqrt{n}\) y \(p_2 > \sqrt{n}\), porque su producto \(p_1 \cdot p_2\) sería mayor que \(n\). Por lo tanto, después de dividir a n entre todos sus primos \(\le \sqrt{n}\), lo que quede de n solo puede ser 1 (si todos sus primos eran pequeños) o un único número primo grande (\(>\sqrt{n}\)).
	• Regla de oro: Todo lo que hagas dentro del if (n % d == 0) con el primo d, debes replicarlo dentro del if (n > 1) usando n como ese último primo.




1. Propiedades Matemáticas Clave (Teoría de Números)

• Teorema Fundamental de la Aritmética: Todo entero \(>1\) se puede escribir de forma única como un producto de potencias de números primos: \(n = p_1^{e_1} \cdot p_2^{e_2} \cdots p_k^{e_k}\).
• El MCD visto como exponentes: Si \(a = \prod p_i^{x_i}\) y \(b = \prod p_i^{y_i}\), entonces:
\(\gcd (a,b)=\prod p_{i}^{\min (x_{i},y_{i})}\)
(Es decir, el MCD toma la menor potencia de cada primo entre ambos números).
• Reducción a coprimos (Normalización por MCD):
Si \(g = \gcd(a, b)\), entonces al definir \(a' = \frac{a}{g}\) y \(b' = \frac{b}{g}\), se cumple siempre que \(\gcd(a', b') = 1\).
	• Utilidad en problemas: Permite eliminar el "ruido" o la parte idéntica entre dos números para aislar únicamente los factores primos donde sus exponentes difieren (\(x_i \neq y_i\)).
• Minimización por potencia pura (\(p^{k}\)):
Cuando un problema pide el entero positivo más pequeño \(c\) que cumpla una condición de divisibilidad o MCD, la respuesta óptima casi siempre es una potencia de un solo primo (\(p^{k}\)). Multiplicar primos distintos aumenta el valor de \(c\) sin aportar ventaja cuando basta con superar el exponente de un solo primo.

2. Patrones de Pensamiento para Futuros Problemas

1. "Divide entre el MCD primero": Siempre que un enunciado involucre \(\gcd(a, b)\), \(\text{lcm}(a, b)\) o razones \(\frac{a}{b}\), prueba escribir \(a = g \cdot a'\) y \(b = g \cdot b'\) con \(\gcd(a', b') = 1\). Esto simplifica ecuaciones y te permite analizar casos por separado.
2. Descarta casos triviales o imposibles al inicio: Antes de factorizar o ejecutar algoritmos pesados, verifica igualdades (\(a = b\)), ceros o unos (\(n = 1\)).
3. Usa tipos de 64 bits (long en Java / long long en C++): Aunque \(a, b \le 10^9\) quepan en un int de 32 bits, operaciones como d * d <= n o multiplicar c *= d dentro de un while pueden desbordar fácilmente el límite de \(2 \cdot 10^9\).



*/