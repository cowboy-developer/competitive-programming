//https://codeforces.com/problemset/problem/1676/E

#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve() {
    int n, q;
    cin >> n >> q;
    vector<int> a(n);
    for (int &x : a) cin >> x;

    sort(a.rbegin(), a.rend());
    partial_sum(a.begin(), a.end(), a.begin());

    while(q--){
        int x;
        cin >> x;
        auto it = lower_bound(a.begin(), a.end(), x);
        cout << (it == a.end() ? -1 : int(it - a.begin()) + 1) << '\n';
    }
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    cin >> t;
    while(t--){
        solve();
    }
    return 0;
}