#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    string s;;
    int q; 
    cin >> s >> q;
    
    int n = s.size();
    vi pref(n+1, 0);
    for(int i=1; i<n; ++i)
        pref[i] = (s[i]==s[i-1]) + pref[i-1];

    while(q--){
        int l, r; 
        cin >> l >> r;
        cout << pref[r-1]-pref[l-1] << '\n';
    }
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