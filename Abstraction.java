
/*1. Create an abstract class School with abstract method takeAttendance(String name) and concrete method ringBell() 
   implement the same in a child class*/

abstract class School
{
	abstract void takeAttendance(String name);
	
	void ringBell() {
		System.out.println("Bell is ringing");
	}
	}
class InterSchool extends School{

	@Override
	void takeAttendance(String name) {
		System.out.println("Attedance Taken: " + name);
		
	}
	
}

public class Abstraction  {

	public static void main(String[] args) {
		InterSchool active = new InterSchool();
		 active.ringBell();
		 active.takeAttendance("Shalini A");

	}

}
