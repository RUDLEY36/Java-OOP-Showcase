
public class App {
    public static void main(String[] args) throws Exception {

        Employee m = new Manager(10, 50000, "Mehmet");
        Employee d = new Developer(25, 35000, "Fatih");
        Employee i = new Intern(35, 20000, "Arda");
        Department dep = new Department();
        Employee[] rapor = { m, i };
        Employee[] employeelist = { m, d, i };
        Employee[] projectworkerlist = { m, d, i };
        dep.workeradd(employeelist);
        dep.workerİnfos(employeelist);
        dep.listReports(rapor);
        Project project = new Project("Project1", m);
        project.showLeaderinfos();
        project.showProjectteam(projectworkerlist);

        if (m instanceof Manager m2) {
            m2.assignTask(d);
            m2.calculatebonus();
        }

        try {
            Intern ı = (Intern) i;
            i.work();
        } catch (ClassCastException error) {
            System.out.println(error.getMessage());
        }

    }
}
