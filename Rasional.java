public class Rasional {

    private int pembilang;
    private int penyebut;

    public Rasional() {
        pembilang = 0;
        penyebut = 1;
    }

    public Rasional(int pbl, int pyb) {
        pembilang = pbl;
        penyebut = pyb;
    }

    public boolean isRasional() {
        return penyebut != 0;
    }

    public void Sederhana() {

        int temp, A, B;

        if (penyebut == 0)
            return;

        A = (pembilang < penyebut) ? penyebut : pembilang;
        B = (pembilang < penyebut) ? pembilang : penyebut;

        for (; B != 0;) {
            temp = A % B;
            A = B;
            B = temp;
        }

        pembilang /= A;
        penyebut /= A;
    }

    public double Cast() {
        return (penyebut == 0) ? 0.0 : (double) pembilang / penyebut;
    }

    public boolean moreThan(Rasional A) {
        return pembilang * A.penyebut > penyebut * A.pembilang;
    }

    public boolean lessThan(Rasional A) {
        return pembilang * A.penyebut < penyebut * A.pembilang;
    }

    public boolean lessEqual(Rasional A) {
        return pembilang * A.penyebut <= penyebut * A.pembilang;
    }

    public boolean greaterEqual(Rasional A) {
        return pembilang * A.penyebut >= penyebut * A.pembilang;
    }

    public void unaryPlus(Rasional A) {
        pembilang = pembilang * A.penyebut + penyebut * A.pembilang;
        penyebut = penyebut * A.penyebut;
    }

    public void minus(Rasional A) {
        pembilang = pembilang * A.penyebut - penyebut * A.pembilang;
        penyebut = penyebut * A.penyebut;
    }

    public void kali(Rasional A) {
        pembilang = pembilang * A.pembilang;
        penyebut = penyebut * A.penyebut;
    }

    public void bagi(Rasional A) {
        pembilang = pembilang * A.penyebut;
        penyebut = penyebut * A.pembilang;
    }

    public void negasi() {
        pembilang = -pembilang;
    }

    public void cetak() {
        System.out.println(pembilang + "/" + penyebut);
    }
}