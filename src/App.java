public class App {
    public static void main(String[] args) throws Exception {
        boolean kör = true;

        while (kör) {
            try {

                IO.println("\n --- MENY ---!");
                IO.println("1. Addition");
                IO.println("2. Subtraktion");
                IO.println("3. Gånger");
                IO.println("4. Dela");
                IO.println("5. Avlsuta");
                IO.println("Ange val: ");

                int val = Integer.parseInt(IO.readln());

                IO.println("Ange tal1: ");
                double tal1 = Integer.parseInt(IO.readln());

                IO.println("Ange tal2: ");
                double tal2 = Integer.parseInt(IO.readln());

                double reslultat = 0;

                if (val == 1) {
                   reslultat = tal1 + tal2;
                   IO.println(reslultat);
                   
                } else if(val == 2) {
                    reslultat = tal1 - tal2;
                    IO.println(reslultat);

                }else if(val == 3) {
                    //reslultat = IO.println(Math.multiplyExact(tal1, tal1));
                    reslultat = tal1 * tal2;
                    IO.println(reslultat);

                }else if(val == 4) {
                    reslultat = tal1 / tal2;
                    IO.println(reslultat);   

                } else if(val == 5){
                    break;

                } else{
                    IO.println("Försök igen!");
                }

            } catch (NumberFormatException e) {
                IO.println("FEL: använd siffror!");
                continue;
                
            }

            IO.readln("Tryck på en knapp för att köra igen!");

        }
    }
}
