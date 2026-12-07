//https://codeforces.com/problemset/problem/520/B
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    ll n, m;
    cin >> n >> m;

    int ans = 0;
    while(m>n){
        if(m&1)
            ++m;
        else
            m>>=1; //    >>=1 <--> /=2
        ++ans;
    }
    cout << ans + (n-m)<< "\n";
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