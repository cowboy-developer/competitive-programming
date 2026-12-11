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
    string s;
    cin >> s;
    
    int i=0, cnt;
    vi a(n,0);
    while(i<s.size()){
        cnt = 1;
        while(s[i]=='L' || s[i]=='R'){
            a[i++]=cnt++;
        }

        cnt = 1;
        while(s[i]=='U' || s[i]=='D'){
            a[i++]=cnt++;
        }
    }

    ll sum = 0;

    for(int x=0; x<n-1; ++x){
        if(s[x]=='L' && s[x+1]=='R')
            sum+=a[x];
        if(s[x]=='R' && s[x+1]=='L')
            sum+=a[x];      
        if(s[x]=='U' && s[x+1]=='D')
            sum+=a[x];
        if(s[x]=='D' && s[x+1]=='U')
            sum+=a[x];
    }
    cout << sum << '\n';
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
void solve2(){
    int n;
    string s;
    cin >> n >> s;

    // Función lambda para saber el eje: true = horizontal, false = vertical
    auto esHorizontal = [](char c){
        return c == 'L' || c == 'R';
    };

    ll ans = 0;
    int racha = 1; //Equivalente a tu 'cnt'

    for(int i=1; i<n; ++i){
        // Si seguimos en el mismo eje (ambos horizontales o ambos verticales)
        if(esHorizontal(s[i]) == esHorizontal(s[i - 1])){
            // Si son direcciones distintas dentro del mismo eje, es un giro opuesto
            if(s[i] != s[i - 1]){
                ans += racha;
            }
            racha++;
        }else{
            // Cambiamos de eje, se reinicia la racha
            racha = 1;
        }
    }

    cout << ans << '\n';
}
*/