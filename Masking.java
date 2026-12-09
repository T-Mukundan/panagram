
import java.util.*;

public class Masking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        boolean[] tile = new boolean[n];
        char[] color = new char[n];

        Arrays.fill(color, 'a');

        char current = 'a';

        for (int i = 0; i < q; i++) {

            int type = sc.nextInt();

            if (type == 1) {

                int x = sc.nextInt() - 1;

                if (!tile[x]) {
                    tile[x] = true;
                } else {
                    tile[x] = false;
                    color[x] = current;
                }

            } else {

                current = sc.next().charAt(0);

            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            if (!tile[i]) {
                ans.append(current);
            } else {
                ans.append(color[i]);
            }
        }

        System.out.println(ans);
    }
}
