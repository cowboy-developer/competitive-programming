#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    string s;
    cin >> s;

    if(s.back()=='L'){
        cout << -1 << '\n';
        return;
    }
    
    ll ans = 1;
    for(int i=s.size()-1; i>=0; --i){
        if(s[i]=='S')
            ans+=(ans+1);
        else
            ans+=1;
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