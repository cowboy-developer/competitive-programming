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
    vi a(n);

    for(int i=0; i<n; ++i){
        cin >> a[i];
    }
    for(int i=0; i+1<n; ++i)
        if( abs(a[i]-a[i+1]) > 1 ){
            cout << "-1\n";
            return;
        }
    
    int claps = 0;
    for(int i=0; i<n; ++i){
        bool cl = (i>0 && a[i] == a[i-1]+1);
        bool cr = (i<n-1 && a[i] == a[i+1]+1);

        if(!cl && !cr)
            ++claps;
    }
    cout << claps << '\n';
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