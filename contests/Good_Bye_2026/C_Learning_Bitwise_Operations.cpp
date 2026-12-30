#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n, k;
    cin >> n >> k;
    vi a(n);
    for(int &x: a)
        cin >> x;

    auto dfs = [&](auto& self, int b, const vi& cand) -> int {
        if(b<0 || (int)cand.size() == k){
            int orsi = 0, andi = (1<<20) - 1;
            for(int i=0; i<k; ++i){
                orsi |= cand[i];
                andi &= cand[i];
            }
            return orsi - andi;
        }

        vi z, o;
        for(int x : cand){
            if( (x >> b) & 1) 
                o.push_back(x);
            else 
                z.push_back(x);
        }

        if((int)z.size() >= k && (int)o.size() >= k)
            return min(self(self, b - 1, z), self(self, b - 1, o));
        

        if((int)z.size() >= k) 
            return self(self, b - 1, z);
        if((int)o.size() >= k) 
            return self(self, b - 1, o);
        
        return self(self, b - 1, cand);
    };

    cout << dfs(dfs, 19, a) << '\n';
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