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
    int cnt[2] = {0, 0}, idx[2] = {0, 0};

    for (int i = 1; i <= n; ++i) {
        int x;
        cin >> x;
        cnt[x & 1]++;
        idx[x & 1] = i;
    }

    cout << (cnt[0] == 1 ? idx[0] : idx[1]) << '\n';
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
    /* void solve2() {
        int n;
        cin >> n;
        pii p1 = {0, -1}, p2 = {0, -1};
        for(int i=1; i<=n; ++i){
            int x; cin >> x;
            if(x&1){
                ++p1.first;
                p1.second = i;
            }
            else{
                ++p2.first;
                p2.second = i;
            }
        }
        if(p1.first<p2.first)
            cout << p1.second << '\n';
        else
            cout << p2.second << '\n';
    } */