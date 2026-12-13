#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

const int maxL = 1e3+1;
vector<vector<int>> dp(maxL, vector<int>(maxL, 0));

void solve() {
    int n;
    cin >> n;
    int X=-1, Y=-1;
    for(int i=0; i<n; ++i){
        int a, b; cin >> a >> b;
        ++dp[a][b];
        X=max(X, a);
        Y=max(Y, b);
    }
    for(int i=1; i<=X; ++i){
        for(int j=1; j<=Y; ++j){
            dp[i][j]+=max(dp[i-1][j], dp[i][j-1]);
        }
    }
    
    cout << dp[X][Y] << '\n';
    
    for(int i=1; i<=X; ++i){
        for(int j=1; j<=Y; ++j){
            dp[i][j]=0;
        }
    }
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    cin >> t;
    while(t--)
        solve();
    
    return 0;
}