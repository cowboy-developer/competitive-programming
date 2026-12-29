//https://codeforces.com/problemset/problem/1927/D
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

vi nextDiff(const vi &a, int n){
    vi nxt(n+1, n);
    for(int i=n-1; i>=0; --i)
        nxt[i] = (a[i] != a[i+1]) ? (i+1) : nxt[i+1];
        //Si son iguales comparten indice diferente, y si no entonces este cambia.
    return nxt;
}

void solve() {
    int n;
    cin >> n;
    vi a(n+1);
    for(int i=0; i<n; ++i)
        cin >> a[i];
    a[n] = -1; // Centinela seguro (ai >= 1)

    vi h = nextDiff(a, n);

    int q; cin >> q;
    for(int i=0; i<q; ++i){
        int l, r; 
        cin >> l >> r;
        --l; --r;
        if(h[l]==h[r])
            cout << "-1 -1\n";
        else
            cout << l+1 << " " << h[l]+1 <<'\n';
        
    }
    cout << '\n';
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
/*
Practica con:
https://codeforces.com/problemset/problem/1800/D 1100
https://codeforces.com/problemset/problem/313/B  1200
https://codeforces.com/problemset/problem/1793/C 1200
https://codeforces.com/problemset/problem/1857/D 1200
https://codeforces.com/problemset/problem/1843/D 1300
https://codeforces.com/problemset/problem/1932/C 1400




*/