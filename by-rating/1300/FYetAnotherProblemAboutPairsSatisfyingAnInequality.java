import java.util.*;

public class FYetAnotherProblemAboutPairsSatisfyingAnInequality {
    static Scanner in = new Scanner(System.in);
    
    static void solve(){
        int n = in.nextInt();
        int [] a = new int[n+1];
        long [] freq = new long[n+1];

        for(int i=1; i<=n; ++i){
            int x = in.nextInt();
            if(x>n||x>=i){
                a[i]=-1;
                continue;
            }
            a[i]=x;
            ++freq[x];
        }

        for(int i=n-1; i>0; --i)
            freq[i]+=freq[i+1];

        long ans = 0;
        for(int i=1; i<n-1; ++i){
            if(a[i]==-1)
                continue;
            ans+=freq[i+1];
        }
        System.out.println(ans);

    }
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0){
            solve();
        }

        in.close();
    }
}

/*
#include <iostream>
#include <vector>

using namespace std;

void solve() {
    int n;
    cin >> n;
    vector<int> a(n + 1);
    for (int i = 1; i <= n; ++i) {
        cin >> a[i];
    }

    // pref[i] guarda cuántos índices k <= i cumplen a[k] < k
    vector<int> pref(n + 1, 0);
    long long ans = 0;

    for (int j = 1; j <= n; ++j) {
        pref[j] = pref[j - 1];//Aquí se hace el barrido de izquierda a derecha
        
        if (a[j] < j) {
            // Buscamos índices i válidos tales que i < a[j] (es decir, i <= a[j] - 1)
            if (a[j] - 1 >= 1) {
                ans += pref[a[j] - 1];
            }
            // Marcamos el índice actual como válido para futuros elementos
            pref[j]++;
        }
    }

    cout << ans << "\n";
}

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    
    int t;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}

*/