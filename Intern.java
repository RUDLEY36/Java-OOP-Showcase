public class Intern extends Employee {

Intern(int id , double salary , String name){
super(id, salary, name);   
}


void work(){
System.out.println(this.name + " is learning about java\nid : " + this.id);

}


public String toString(){


return "Intern name : " + this.name + "\n" + "Intern id : " + this.id + "\n" + "Intern salary : " + this.salary + "\n";
            
}

}
