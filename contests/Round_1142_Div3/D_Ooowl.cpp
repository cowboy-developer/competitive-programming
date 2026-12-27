#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n, k;
    cin >> n >> k;
    string s; cin >> s;
    
    //prefO[i] = cantidad de 'o' en s[0 ... i-1]
    vector<int> prefO(n+1, 0);
    for(int i=0; i<n; ++i){
        prefO[i+1] = prefO[i] + (s[i]=='o'?1:0);
    }

    // hasL[i] = true si existe al menos una 'l' en s[i ... n-1]
    vector<bool> hasL(n+1, false);
    for(int i=n - 1; i>=0; --i){
        hasL[i] = hasL[i+1] || (s[i]=='l');
    }

    int maxLen = 0;

    // Probamos cada posición i (1 <= i <= n - 2) como nuestra 'w'
    for(int i=1; i<=n-2; ++i){
        int costW =(s[i]=='w')?0:1;//Esto es para asegurar una 'w'
        int costL = hasL[i+1]?0:1;//Esto para asegurar una 'l'
        int totalCostWL = costW+costL;//Cuánto nos costó asegurarlas

        if(totalCostWL<=k){//Si k fue suficiente
            int remK = k-totalCostWL;//k sobrantes para asegurar tantas letras 'o' como sea posible antes de 'w'
            int countO = min(i, prefO[i]+remK);//prefO[i]+remK es la suma de las 'o' que ya venían gratis más las nuevas 'o'
            //Se usa min() porque solo existen i caracteres en total. No puedes tener más 'o' que el espacio físico disponible.

            if(countO>=1){//
                maxLen = max(maxLen, countO+2);//Cantidad de o's más la 'w' y la 'l'
            }
        }
    }

    cout << maxLen << '\n';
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