//https://codeforces.com/contest/489/problem/C
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve(){
    int m, s;
    cin >> m >> s;

    // Casos imposibles: no debe haber ceros a la izquierda, la suma excede el máximo posible (todos 9s)
    if((s == 0 && m > 1) || s > 9 * m){
        cout << "-1 -1\n";
        return;
    }

    string maximo(m, '0');
    string minimo(m, '0');

    // Construir el máximo (de izquierda a derecha)
    string mx(m, '0');
    for(int i = 0; i < m; ++i){
        int d = min(9, s);
        mx[i] = d + '0';
        s -= d;
    }

    // Construir el mínimo (de derecha a izquierda reservando 1)
    string mn = mx;
    reverse(mn.begin(), mn.end());

    if(mn[0] == '0' && m > 1){
        mn[0] = '1';
        for(int i = 1; i < m; ++i){
            if (mn[i] > '0'){
                mn[i]--;
                break;
            }
        }
    }

    cout << mn << " " << mx << "\n";
}

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    // cin >> t;
    while (t--)
    {
        solve();
    }
    return 0;
}

