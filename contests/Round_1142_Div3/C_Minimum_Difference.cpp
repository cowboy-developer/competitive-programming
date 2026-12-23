#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    ll n, s;
    cin >> n >> s;

    ll minSum = n*(n+1)/2;
    if(s<minSum)
        cout << -1 << '\n';
    else{
        ll sob = s-minSum;
        ll q=sob/n;
        ll r = sob%n;

        vll a(n);
        for(int i=0; i<n; ++i){
            a[i]=i+1+q;

            if(i>=n-r)
                ++a[i];
        }

        for(int i=0; i<n; ++i)
            cout << a[i] << (i+1 < n ? ' ' : '\n');
    } 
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