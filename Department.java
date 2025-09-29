import java.util.Random;

public class Department {
    Random rand = new Random();
    static int workersnumber = 0;

    void workerİnfos(Employee[] e) {
        for (Employee l : e) {
            System.out.println(l.toString());
        }
    }

    static void workeradd(Employee[] e) {

        for (Employee l2 : e) {
            workersnumber++;
            System.out.println("Yeni çalışan " + l2.name + " şirketimize kaydedildi");
            System.out.println("Aktif çalışan sayısı : " + workersnumber);
            System.out.println();
        }
    }

    void listReports(Employee[] e) {
          for(Employee l3 : e){
            System.out.println(l3.name + " earned " + rand.nextInt(20000,70000) + " to our company this month");
            System.out.println("Worker id : " + l3.id);
            System.out.println();
          }  
    }

}
