public class Student {

    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;

    private static int jumlahObjek = 0;

    public Student(String n, String a, int ag, double math, double eng, double sci){
        name = n;
        address = a;
        age = ag;
        mathGrade = math;
        englishGrade = eng;
        scienceGrade = sci;
        jumlahObjek++;
    }

    private double getAverage(){
        return (mathGrade + englishGrade + scienceGrade) / 3;
    }

    public boolean statusAkhir(){
        return getAverage() >= 61;
    }

    public void displayMessage(){

        System.out.println("Nama: " + name);
        System.out.println("Alamat: " + address);
        System.out.println("Umur: " + age);
        System.out.println("Rata-rata: " + getAverage());

        if(statusAkhir()){
            System.out.println("Status: Lolos");
        }else{
            System.out.println("Status: Remidi");
        }
    }

    public static void jumlahObjek(){
        System.out.println("Jumlah objek Student yang dibuat: " + jumlahObjek);
    }
}