import java.util.Random;

public class Manager extends Employee implements Payable {

Manager(int id , double salary , String name){
super(id, salary, name);   
}

void work(){
System.out.println(this.name + " is managing the projects\nid : " + this.id);
}

public String toString(){


return "Manager name : " + this.name + "\n" + "Manager id : " + this.id + "\n" + "Manager salary : " + this.salary + "\n";
        
           
}

void assignTask(Employee worker){
Random rand = new Random();
String task = " ";
switch(rand.nextInt(1,5)){
    case 1 -> task = "Work";
    

    case 2 -> task = "Clean";
   

    case 3 -> task = "Get a coffee";


    case 4 -> task = "Get the files";
}

System.out.println("Manager task " + worker.name + " to " + task);

}

public void calculatebonus(){
  System.out.println(this.name + " this month bonus is : " + this.salary*0.2);
}

}
