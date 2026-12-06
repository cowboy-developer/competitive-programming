//https://codeforces.com/contest/1692/problem/G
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
    vi a(n);
    for(int &x : a) cin >> x;//Rapidez en la escritura

    int ans = 0, len = 1;
    for(int i=1; i<n; i++) {
        if(a[i-1]<2 * a[i])//Que se vayan acumulando indicando que sí se puede hacer un arreglo continuo hasta ese punto
            len++;
        else//Reiniciar len
            len = 1;
    
        if (len >= k + 1) 
            ++ans; //Revisa cuánto sub arreglos podemos formar hasta ese punto
    }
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