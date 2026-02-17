

  public class CheckVehicle implements Vehicle {
  
  public static void main(String[] args) { 
	  // TODO Auto-generated method stub
	  CheckVehicle trans =new CheckVehicle();
  trans.applyBrake();
  trans.drive(); 
  }
  
  @Override 
  public void drive()
  { 
	  System.out.println("Safe Drive");
  
  }
  
  @Override 
  public void applyBrake()
  {
  
  System.out.println("Brake Applied"); 
  }
  
  }
 
