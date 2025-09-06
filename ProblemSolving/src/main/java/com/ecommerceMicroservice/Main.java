package  com.ecommerceMicroservice;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import static java.lang.Math.min;

public class Main {
    public static void main(String[] args) {

        int test_cases;
        int count = 0;

        Scanner sc = new Scanner(System.in);
        test_cases = sc.nextInt();
        while (test_cases-- > 0) {
            Long ans = 0L;
            count++;
            int n = sc.nextInt();
            int k = sc.nextInt();
            if(count==81) System.out.println(n+"**************** "+k);
            if (n <= k) {
                System.out.println(n * 3);
                continue;
            }
            Map<Long, Integer> mp = new TreeMap<>();
            Map<Long, Integer> x = new TreeMap<>();
            x.put(1L, 0);
            for (int i = 29; i >= 1; i--) {
                Long temp = (long) Math.pow(3, i);
                x.put(temp, i);
                //  System.out.println(temp);
                while (n >= temp) {
                    mp.put(temp, mp.getOrDefault(temp, 0) + 1);
                    n -= temp;
                    k--;
                }
            }

            if (k - n < 0) {
                System.out.println(-1);
                continue;
            }
            k -= n;
            while (k >= 2) {
                Map<Long, Integer> updates = new TreeMap<>();
                for (Long key : ((TreeMap<Long, Integer>) mp).descendingKeySet()) {

                    Integer value = mp.get(key);
                    if (key == 1) continue;

                  //  System.out.println(key + " " + value + " " + k);

                    int take = Math.min(value, k / 2);
                    updates.put(key / 3, updates.getOrDefault(key / 3, 0) + take * 3);
                    updates.put(key, updates.getOrDefault(key, 0) - take);

                    k -= take * 2;
                    if (k <= 1) break;
                }
                for (Map.Entry<Long, Integer> e : updates.entrySet()) {
                    System.out.println(e.getKey() + " * " + e.getValue());
                    mp.put(e.getKey(), mp.getOrDefault(e.getKey(), 0) + e.getValue());
                }

            }

            System.out.println("**************");
            for (Map.Entry<Long, Integer> entry : mp.entrySet()) {
                Long key = entry.getKey();
                Integer value = entry.getValue();

             //   Long now = (long) Math.pow(3, x.get(key) + 1) * (long) value + (long) x.get(key) * (long) Math.pow(3, x.get(key) - 1) * (long) (value);
            //     System.out.println(key + " " + value + " " + count + " " );

                ans += (long) Math.pow(3, x.get(key) + 1) * (long) value + (long) x.get(key) * (long) Math.pow(3, x.get(key) - 1) * (long) (value);
            }
            ans += n * 3;

            System.out.println(ans);

        }
    }
}
