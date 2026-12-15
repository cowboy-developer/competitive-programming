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
    vi a(n+1);
    for(int i=1; i<=n; ++i)
        cin >> a[i];

    map<int, int> last;
    map<int, int> freq;

    int str = 1;
    ll ans=0;

    for(int j=1; j<=n; ++j){
        if(j>=2){
            int nI = a[j-1];

            if(last.count(nI)&&last[nI]>=str+1){
                int nStr = last[nI];
                while(str<nStr){
                    freq[a[str]]--;
                    ++str;
                }
            }

            last[nI]=j-1;
        }
        ans+=freq[a[j]];
        freq[a[j]]++;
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