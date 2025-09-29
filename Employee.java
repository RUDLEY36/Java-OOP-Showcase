import java.util.Random;



public abstract class Employee {
Random rand = new Random();

int id;
double salary;
String name;

Employee(int id , double salary , String name){
this.id = id;
this.salary = salary;
this.name = name;
}

 void clockln(){
   System.out.println(this.name + " " + rand.nextInt(9,18) + "'da şirkete giriş yaptı\nid : " + this.id);
 }

abstract void work();

public abstract String toString();

}
