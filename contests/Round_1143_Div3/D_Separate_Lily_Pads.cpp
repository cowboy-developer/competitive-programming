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

    map<ll, ll> freq;
    for (int i=0; i<n; ++i) {
        ll x;
        cin >> x;
        ++freq[x];
    }

    ll ans = 0;
    const ll LIMIT = (1LL << 30);
    map<int, ll> pow2Freq;

    for(auto &[x, count] : freq){
        if(x >= LIMIT){
            pow2Freq[__builtin_ctzll(x)] += count;
            continue;
        }
        if(count > 1){
            ll mF = count - 1;
            ans += mF;
            ll nP = x + (x & -x);
            if(nP >= LIMIT)
                pow2Freq[__builtin_ctzll(nP)] += mF;
            else
                freq[nP] += mF;
        }
    }

    for(auto &[k, count] : pow2Freq){
        if(count > 1){
            ll mF = count - 1;
            ans += mF;
            pow2Freq[k + 1] += mF;
        }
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