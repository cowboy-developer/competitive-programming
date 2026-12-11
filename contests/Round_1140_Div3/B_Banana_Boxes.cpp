#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n;
    cin >> n;
    vector<pair<int, int>> a(n, {0,0});

    for(int i=0; i<n; ++i){
        cin >> a[i].first;
        a[i].second = i+1;
    }

    sort(a.begin(), a.end(), greater<>());
    ll sum = 0;
    for(int i=1; i<n; ++i)
        sum+=abs(a[i-1].second-a[i].second);

    sum+=a[0].second-1;
    cout << sum << "\n";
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
void solve2(){
    int n;
    cin >> n;
    vector<int> pos(n + 1);

    for(int i = 1; i <= n; ++i){
        int x;
        cin >> x;
        pos[x] = i; // pos[x] guarda la caja donde hay 'x' plátanos
    }

    // Iniciamos en la caja 1 (pos[0] = 1) para unificar todo en un solo bucle
    pos[0] = 1;
    ll ans = 0;

    // Recorremos desde el máximo (n) bajando hasta 1, sumando la distancia desde el punto previo
    for (int x = n; x >= 1; --x) {
        int prev_box = (x == n) ? 1 : pos[x + 1];
        ans += abs(pos[x] - prev_box);
    }

    cout << ans << '\n';
}

*/