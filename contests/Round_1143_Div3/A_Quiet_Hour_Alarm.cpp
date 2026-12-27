#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int a, d, l, r, k;
    cin >> a >> d >> l >> r >> k;
    
    int ans = a;
    if(ans>=l && ans<=r)
        ans = r+1;

    for(int i=0; i<k-1; ++i){
        ans+=d;
        if(ans>=l && ans<=r)
            ans = r+1;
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