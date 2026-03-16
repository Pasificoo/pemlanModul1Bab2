public class RasionalDemo {

    public static void main(String[] args) {

        Rasional R1 = new Rasional(1,2);
        Rasional R2 = new Rasional(1,3);
        Rasional R3 = new Rasional(2,5);

        System.out.println("R1.isRasional : " + R1.isRasional());
        System.out.println("R2.isRasional : " + R2.isRasional());
        System.out.println();

        System.out.println("R1 > R2 : " + R1.moreThan(R2));
        System.out.println("R1 < R2 : " + R1.lessThan(R2));
        System.out.println("R1 <= R2 : " + R1.lessEqual(R2));
        System.out.println("R1 >= R2 : " + R1.greaterEqual(R2));
        System.out.println();

        System.out.print("R1 : ");
        R1.cetak();
        System.out.print("R2 : ");
        R2.cetak();
        System.out.println();

        R1.Sederhana();
        R2.Sederhana();

        System.out.print("R1 : ");
        R1.cetak();
        System.out.print("R2 : ");
        R2.cetak();
        System.out.println();

        System.out.println("Cast ke double");
        System.out.println("R1 : " + R1.Cast());
        System.out.println("R2 : " + R2.Cast());
        System.out.println();

        R1.negasi();
        System.out.print("Unary - R1 : ");
        R1.cetak();
        System.out.println();

        R1.unaryPlus(R2);
        System.out.print("R1 + R2 : ");
        R1.cetak();
        System.out.println();

        R1.minus(R3);
        System.out.print("R1 - R3 : ");
        R1.cetak();

        R1.kali(R3);
        System.out.print("R1 * R3 : ");
        R1.cetak();

        R1.bagi(R3);
        System.out.print("R1 / R3 : ");
        R1.cetak();
    }
}