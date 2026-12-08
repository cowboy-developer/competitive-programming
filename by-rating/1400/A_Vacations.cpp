//https://codeforces.com/problemset/problem/698/A
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
using vi = vector<int>;
using vll = vector<ll>;
using pii = pair<int, int>;

#define all(x) (x).begin(), (x).end()
#define sz(x) (int)(x).size()

void solve(){//Enfoque bottom up
    int n;
    cin >> n;
    int a[n];

    for(int i=0; i<n; ++i)
        cin>>a[i];

    const int INF = INT_MAX;
    // Estados iniciales para el día 0
    int prev_rest = 1;
    int prev_contest = (a[0] == 1 || a[0] == 3) ? 0 : INF;
    int prev_sport = (a[0] == 2 || a[0] == 3) ? 0 : INF;

    for (int i = 1; i < n; ++i) {
        int cur_rest = 1 + min({prev_rest, prev_contest, prev_sport});

        int cur_contest=(a[i] == 1 || a[i] == 3)?min(prev_rest, prev_sport):INF;
        int cur_sport=(a[i] == 2 || a[i] == 3)?min(prev_rest, prev_contest):INF;

        prev_rest = cur_rest;
        prev_contest = cur_contest;
        prev_sport = cur_sport;
    }

    int ans = min({prev_rest, prev_contest, prev_sport});
    cout << ans << '\n';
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
/* Enfoque top down
const int INF = 1e9;
int n;
vector<int> a;
vector<vector<int>> memo;

// last: 0 = descanso, 1 = concurso, 2 = deporte
int solve(int day, int last) {
    if (day == n) return 0;
    if (memo[day][last] != -1) return memo[day][last];

    // Opción 1: descansar hoy
    int ans = 1 + solve(day + 1, 0);

    // Opción 2: hacer concurso hoy
    if ((a[day] == 1 || a[day] == 3) && last != 1) {
        ans = min(ans, solve(day + 1, 1));
    }

    // Opción 3: hacer deporte hoy
    if ((a[day] == 2 || a[day] == 3) && last != 2) {
        ans = min(ans, solve(day + 1, 2));
    }

    return memo[day][last] = ans;
}*/