package methods;

public class Car {

	public static void carinfo(String name,int model,String color) 
	{	
	   	 System.out.println("Name:"+name);
	   	 System.out.println("Model:"+model);
	   	 System.out.println("Color:"+color);
					
		}
	   
	    public static void main(String[] args) {
	    	Car.carinfo("suskai",23455,"pink");	
	    	Car.carinfo("maruti",23450,"red");	
	    	Car.carinfo("kia",23452,"yellow");	
			}
	         
		}