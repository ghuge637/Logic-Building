// # Paint for the Rooms: Single vs. Bulk Packs

// ## Problem

// There are `N` rooms. Room `i` needs `litres[i]` litres of paint. All paint is pooled, so it can be shared between rooms.

// You can buy:

// - A single-litre pack for cost `a`
// - A bulk pack containing `S` litres for cost `b`

// You may buy any number of either pack. Buying more paint than needed is allowed.

// Find the minimum cost to buy enough paint for all the rooms.

// ## Input

// The exact input format is not specified in the reconstructed notes.

// One possible format is:

// ```text
// N
// litres[0] litres[1] ... litres[N-1]
// a b S
// input::--- 
//   N = 3
//   litters [3 4 2]
//   a = 6, b = 25, s = 5
// Output - 49

import java.util.*;

class Paint_for_the_Rooms {
    public static long solve(long total, long a, long b, long s){
        if(s*a <= b) return total*a;
        
        long big = total /s;
        long rem = total % s;
        
        return big*b + Math.min(rem*a, b);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        int total = 0;
        for(int i = 0; i<n; i++){
            total += sc.nextLong();
        }
        
        long a = sc.nextLong();
        long b = sc.nextLong();
        long s = sc.nextLong();
        
        System.out.print(solve(total,a,b,s));
    }
}

