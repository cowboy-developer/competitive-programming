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
    string s; cin >> s;

    int ans=0, racha=1;
    for(int i=1; i<s.size(); ++i){
        if(s[i-1]==s[i])
            ++racha;
        else{
            if(racha>1)
                ++ans;
                racha = 1;
            }
    }
        
    if(racha>1)
        ++ans;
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