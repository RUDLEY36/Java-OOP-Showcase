public class Project {
String projectname;
Employee projectleader;

Project(String projectname , Employee projectleader ){
this.projectname = projectname;
this.projectleader = projectleader;
}

void startProject(){
System.out.println(this.projectname + " is started");
}

void showProjectteam(Employee[] projectteam){
  for(Employee l : projectteam){
      System.out.println("Name : " + l.name);
      System.out.println("İD : " + l.id);
      System.out.println();
  }
}

void showLeaderinfos(){
    System.out.println("Name : " +  projectleader.name);
    System.out.println("İD : " + projectleader.id);
}



}


