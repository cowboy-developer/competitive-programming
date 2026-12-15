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

    // Si k > n + 1, el último elemento será >= 2^(k-1) > 2^n, imposible apagar su bit más alto
    if (k > n + 1) {
        cout << "NO\n";
        return;
    }

    cout << "YES\n";
    if (k == 1) {
        cout << 1 << "\n" << (1LL << n) << "\n";
        return;
    }
    // Para cualquier 2 <= k <= n + 1, siempre podemos dar la secuencia de longitud m = n + 1:
    // [1, 3*2^0, 3*2^1, ..., 3*2^(n-1)]
    int m = n + 1;
    cout << m << "\n";
    cout << 1;
    for (int i = 0; i < n; ++i) 
        cout << " " << (3LL << i);

    cout << "\n";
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