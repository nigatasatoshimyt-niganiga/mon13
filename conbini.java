import java.util.Scanner;

class conbini {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();   // 品数
        int N = sc.nextInt();   // 人数
        int maxvalue = 0;

        int[]ss = new int[M];
        int[]vv = new int[N];

        for (int j = 0; j < M; j++) {
            ss[j] = sc.nextInt();
        }

        for (int i = 0; i < N; i++) {
            vv[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < N; i++) {
            maxvalue = 0;
            for (int j = 0; j < M; j++) {
                if (ss[j] <= vv[i] && maxvalue < ss[j]) {
                    maxvalue = ss[j];
                }

            }

            total += maxvalue;
        }
        System.out.println(total);

        

    
    }
}        