package h2;

public class h2_main {
        public static void main(String[] args) {
            int input = 1;
            boolean x, y, a, b, c;
            switch (input) {
                case 10:
                case 11:
                    x = true;
                    break;
                default:
                    x = false;
                    break;
            }
            switch (input) {
                case 1:
                case 11:
                    y = true;
                    break;
                default:
                    y = false;
                    break;
            }
            boolean E1 = x;
            boolean E2 = y;
            boolean E3 = (x != y);

            a = E1 && E2;
            b = E1 || E3;
            if (x && y)
                c = false;
            else if (x && !y)
                c = true;
            else if (!x && y)
                c = false;
            else
                c = true;

            System.out.printf(
                    "input=%d → x=%b, y=%b, a=%b, b=%b, c=%b%n",
                    input, x, y, a, b, c
            );
        }
}
