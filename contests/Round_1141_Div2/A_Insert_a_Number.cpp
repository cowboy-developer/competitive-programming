#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    ll n, x;
    cin >> n >> x;
    vll a(n);
    for(ll &x : a)
        cin >> x;

    ll sumI=x;
    ll maxI=x;
    
    ll sumF=0;
    ll maxF=0;

    for(int i=0; i<n; ++i){
        maxI = max(maxI, a[i]);
        sumI += maxI;

        maxF=max(maxF, a[i]);
        sumF+=maxF;
        ll helper = sumF+max(maxF, x);

        cout << max(sumI, helper) << (i==n-1?"": " ");
    }
    cout << '\n';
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