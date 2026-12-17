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
    vi xs(n), ys(n);

    for(int &x : xs)
        cin >> x;
    for(int &x : ys)
        cin >> x;

    int mx = 0;

    for(int i=0; i<n-1; ++i){
        for(int j=i+1; j<n; ++j){
            int x = xs[j]-xs[i];
            x*=x;
            int y = ys[j]-ys[i];
            y*=y;
            mx=max(mx, y+x);
        }
    }
    cout << mx << '\n';
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    // cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}