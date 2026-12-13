#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

const int MAX_N = 1000000;
bitset<MAX_N + 1> is_prime;

void sieve() {
    is_prime.set();
    is_prime[0] = is_prime[1] = 0;
    for (int i = 2; i * i <= MAX_N; ++i) {
        if (is_prime[i]) {
            for (int j = i * i; j <= MAX_N; j += i) {
                is_prime[j] = 0;
            }
        }
    }
}

void solve() {
    int n; cin >> n;
    while(n--){
        ll x; cin >> x;
        ll root = round(sqrtl(x));
        if(root * root == x && is_prime[root]) cout << "YES\n";
        else cout << "NO\n";
    }
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    // cin >> t;
    sieve();
    while (t--) {
        solve();
    }
    return 0;
}