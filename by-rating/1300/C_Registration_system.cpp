//https://codeforces.com/problemset/problem/4/C
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve2() {
    int n;
    cin >> n;
    map<string, int> cnt; // map estándar evita colisiones de hash (TLE) y gasta menos RAM

    while (n--) {
        string s;
        cin >> s;
        if (cnt[s] == 0) {
            cout << "OK\n";
        } else {
            cout << s << cnt[s] << '\n'; // No hace falta concatenar ni guardar el nuevo string
        }
        ++cnt[s];
    }
}
/* 
    Más simplificado
    if (cnt[s]++) cout << s << cnt[s] - 1 << '\n';
    else cout << "OK\n";
*/

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    //cin >> t;
    while(t--){
        solve2();
    }
    return 0;
}
   
/*     void solve1() {
        int n;
        cin >> n;
        unordered_map<string, int> m;
    
        for(int i=0; i<n; ++i){
            string s; cin >> s;
            if(m.count(s)==0){
                cout << "OK" << "\n";
                m[s] = 1;
            }else{
                string ns = s + to_string(m[s]);
                m[s] = m[s]+1;
                m[ns] = 1;
                cout << ns << "\n";
            }
        }
    } */


/*

¿Qué simplificamos solve2?
• cnt[s] == 0: En C++, acceder a una llave inexistente en un map<string, int> la inicializa automáticamente en 0, ahorrándote el .count(s).
• Impresión directa (cout << s << cnt[s]): Evita crear un string ns nuevo en cada iteración.
• Incremento unificado (cnt[s]++): Tanto si es la primera vez (0 -> 1) como si ya existía (k -> k + 1), el contador siempre sube en 1 al final del turno.
*/