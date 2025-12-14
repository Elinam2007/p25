import java.util.Scanner;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        long p = 1;
        for (int i = 1; i <= n; i=i+1){

            p = (p * i);

        }
        System.out.println(p);
    }
    }

