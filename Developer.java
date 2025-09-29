public class Developer extends Employee implements Payable {

Developer(int id , double salary , String name){
super(id, salary, name);   
}

void work(){
System.out.println(this.name + " is writing code\nid :" + this.id);
}    

public String toString(){


return "Developer name : " + this.name + "\n" + "Developer id : " + this.id + "\n" + "Developer salary : " + this.salary + "\n";    
}

public void calculatebonus(){
  System.out.println(this.name + " this month bonus is : " + this.salary*0.1);
}

}
