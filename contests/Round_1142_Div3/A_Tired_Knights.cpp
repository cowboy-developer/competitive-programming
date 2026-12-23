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
    vi a(n);

    int nMax = 0;
    for(int i=0; i<n; ++i){
        cin >> a[i];
        nMax=max(nMax, a[i]);
    }

    if(nMax==a[0] || nMax==a[n-1])
        cout << nMax-1 << '\n';
    else
        cout << nMax-2<<'\n';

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