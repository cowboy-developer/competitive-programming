#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n; cin >> n;
    string s; cin >> s;
    
    int cnt = 0;
    for(int i=0; i<n; ++i){
        if(s[i]=='B')
            ++cnt;
    }
    
    string sc;
    for(int i=0; i+1<n; ++i){
        if(s[i]==s[i+1] && s[i]=='R'){
            sc.push_back('B');
            ++i;
        }
    }

    cout << max(cnt+(int)sc.size(), cnt) << '\n';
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