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
    vi a(n, 0);

    for(int i=0; i<n; ++i)
        cin >> a[i];

    sort(a.begin(), a.end());
    for(const int &x : a){
        if(x != 2 && x != 5 && x != 8 && x != 11 && x != 14){

            cout << x <<"\n";
            return;
        }
    }    
    cout << -1 << "\n";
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
void solve2() {
    int n;
    cin >> n;

    int ans = INT_MAX;
    for (int i = 0; i < n; ++i) {
        int x;
        cin >> x;
        // Los casilleros azules están en medio de cada bloque de 3 (2, 5, 8, 11, 14 -> x % 3 == 2)
        if (x % 3 != 2) {
            ans = min(ans, x);
        }
    }

    cout << (ans == INT_MAX ? -1 : ans) << '\n';
}

*/