public class MainStudent {

    public static void main(String[] args) {

        Student s1 = new Student("Anna","Malang",20,80,90,85);
        Student s2 = new Student("Chris","Kediri",21,70,60,75);
        Student s3 = new Student("Budi","Surabaya",19,65,70,68);

        s1.displayMessage();
        s2.displayMessage();
        s3.displayMessage();

        Student.jumlahObjek();
    }
}