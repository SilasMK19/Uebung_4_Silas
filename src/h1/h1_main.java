package h1;

public class h1_main {
        public static void main(String[] args) {
            int zone = 2;        // Beispielwert
            double price;

            switch (zone) {
                case 1:
                    price = 2.00;
                    break;
                case 2:
                    price = 2.35;
                    break;
                case 3:
                case 4:
                    price = 2.85;
                    break;
                case 5:
                    price = 3.55;
                    break;
                default:
                    price = 4.00;
                    break;
            }

            System.out.println("Zone: " + zone + " → Preis: " + price + " €");
        }
}
