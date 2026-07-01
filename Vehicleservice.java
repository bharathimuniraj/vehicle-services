package day12miniproject;
import java.util.*;
abstract class Vehicle
{
String customername;
String vechilename;
String servicetype;
Vehicle(String cn,String vn,String sn)
{
	this.customername=cn;
	this.vechilename=vn;
	this.servicetype=sn;
}
abstract double calculateServiceCharge();
void display()
{
    System.out.println("customer name:"+customername);
    System.out.println("vechilename:"+vechilename);
    System.out.println("servicetype:"+servicetype);
}
}
 class Carservice extends Vehicle
{
	double sparepartscost;
	Carservice(String cn,String vn,String sn,double sparepart)
	{
		super(cn,vn,sn);
		this.sparepartscost=sparepart;
	}
	double calculateServiceCharge(){
        double servicecharge=2000+sparepartscost;
        display();
        System.out.println("sparepartscost:"+sparepartscost);     
        System.out.println("servicecharge:"+servicecharge);
        return servicecharge;
	}
}
class Bikeservice extends Vehicle
{
	double sparepartscost;
	Bikeservice(String cn,String vn,String sn,double sparepart)
	{
		super(cn,vn, sn);
		this.sparepartscost = sparepart;
	}
   double calculateServiceCharge(){
		double servicecharge=800+sparepartscost;
        display();
        System.out.println("sparepartscost:"+sparepartscost);	
        System.out.println("servicecharge:"+servicecharge);	
        return  servicecharge;
   }
}
public class Vehicleservice {

	public static void main(String[] args) {
		Vehicle v;
			
		v=new Carservice("Bharathi","TN10AB1234","chainlube",1200.0);
		v.calculateServiceCharge();
		v=new Bikeservice("Sathya","TN11CD5678","brakecheck",2000.0);
		v.calculateServiceCharge();
    }
}
