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
    ll x;
    cin >> n >> x;
    vector<ll> a(n);
    for(int i = 0; i < n; ++i)
        cin >> a[i];

    string ans("");
    ll prev = 0;

    for(int i=0; i<n; ++i) {
        vector<pair<ll, char>> opciones = {
            {a[i], '-'},
            {a[i] + x, '+'},
            {a[i] * x, '*'}
        };

        sort(opciones.begin(), opciones.end());

        bool posible = false;
        for(auto &p : opciones) {
            if(p.first >= prev){
                prev = p.first;
                ans += p.second;
                posible = true;
                break; // Tomamos la primera (la más pequeña) que cumpla val >= prev
            }
        }

        if(!posible){
            cout << -1 << "\n";
            return;
        }
    }

    cout << ans << "\n";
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
void solve() {
    int n;
    ll x;
    cin >> n >> x;
    vector<ll> a(n);
    for (ll& val : a) cin >> val;

    string ans;
    ans.reserve(n); // Reserva la memoria del string de una sola vez
    ll prev = 0;

    for (ll val : a) {
        // std::array vive en el stack (costo cero de asignación)
        array<pair<ll, char>, 3> opts = {{
            {val, '-'},
            {val + x, '+'},
            {val * x, '*'}
        }};

        sort(opts.begin(), opts.end());

        // Buscamos la primera opción >= prev
        auto it = find_if(opts.begin(), opts.end(), [&](const auto& p) {
            return p.first >= prev;
        });

        if (it == opts.end()) {
            cout << -1 << '\n';
            return;
        }

        prev = it->first;
        ans.push_back(it->second);
    }

    cout << ans << '\n';
}

*/