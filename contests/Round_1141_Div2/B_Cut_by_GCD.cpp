#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

ll mejorCandidato(ll n, ll g) {
    ll mejor = LLONG_MAX;
    for(ll d=2; d*d <= n; ++d){
        if(n%d == 0){
            ll c = d;
            while(g%c == 0)
                c *= d;
            
            mejor = min(mejor, c);
            
            while(n%d == 0)
                n /= d;
        }
    }

    if(n>1){
        ll c = n;
        while(g%c == 0)
            c *= n;

        mejor = min(mejor, c);
    }
    return mejor;
}

void solve(){
    ll a, b;
    cin >> a >> b;

    if(a == b){
        cout << -1 << '\n';
        return;
    }

    ll g = gcd(a, b);
    ll aP = a / g;
    ll bP = b / g;

    ll ans = LLONG_MAX;
    if (aP > 1) 
        ans = min(ans, mejorCandidato(aP, g));
    if (bP > 1) 
        ans = min(ans, mejorCandidato(bP, g));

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