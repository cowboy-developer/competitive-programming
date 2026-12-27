#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n, m;
    cin >> n >> m;
    vector<string> vs(n);

    for(int i=0; i<n; ++i){
        cin >> vs[i];
    }

    sort(vs.begin(), vs.end(), [](const string &a, const string &b){
        int cA = count(a.begin(), a.end(), '#');
        int cB = count(b.begin(), b.end(), '#');
        return cA > cB;
    });

    for(int i=1; i<n; ++i){
        for(int j=0; j<m; ++j){
            if(vs[i][j] == '#' && vs[i-1][j]== '.'){
                cout << "NO\n";
                return;
            }
        }
    }
    cout << "YES\n";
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