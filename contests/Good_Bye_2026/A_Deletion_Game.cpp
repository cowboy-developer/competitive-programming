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
    for(int i=0; i<n; ++i)
    cin >> a[i];
    
    vi h(101, 0);
    for(int i=0; i<n; ++i){
        for(int j=i; j<n && a[i]+a[j] <= 100; ++j){
            h[a[i]+a[j]]=1;
        }
    }

    int ans = 0;
    for(int i=0; i<n; ++i){
        if(h[a[i]])
            ++ans;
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