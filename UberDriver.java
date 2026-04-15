import java.util.Scanner;
import java.util.ArrayList;
class Driver
{
	private String name ;
	private long contact ;

	Driver (String  name , long contact)
	{
		this.name = name ;
		this.contact = contact ;
	}

	public void getDriver()
	{
		System.out.println("\n DRIVER INFO ");
		System.out.println("Driver :"+name);
		System.out.println("Contact :"+contact+"\n");
	}
}
class Cab
{
	static int id = 353345 ;
	private Driver driver ;
	private String number ;
	private String uberId ;
	private String type ;
	private int capacity ;
	private String status = "AVAIL" ;
	private String location = "Deccan" ;

 	String [] typeVehicle = {"hatchback" , "sedan" , "suv" , "muv"};
 	int [] vehicleCapacity = {3 , 4 , 5 , 6} ;

 	{
 		this.uberId = "UBER" + id++ ;
 	}
 	Cab(String number , String type , Driver driver)
 	{
 		this.number = number ;
 		this.type = type.toLowerCase() ;

 	 	int indx = 0 ;
 	 	for(String element : typeVehicle)
 	 	{
 	 		if(type.toLowerCase().equals(element))
 	 		{
 	 			break ;
 	 		}	
 	 		indx++ ;
 	 	}	
 	 	this.capacity = vehicleCapacity[indx] ;
     	this.driver = driver ;

 	}
 	public void getCabDetails()
 	{
 		System.out.println("\n CAB DETAILS") ;
 		System.out.println("UberId :"+uberId) ;
 		System.out.println("Status :"+status) ;
 		System.out.println("Type :"+type) ;
 		System.out.println("Capacity :"+capacity) ;
 		System.out.println("Location :"+location) ;
 		System.out.println("") ;
 	}
 	public String getCabNumber()
 	{
 		return number ;
 	}
 	public Driver getDriver()
 	{
 		return driver ;
 	}
 	public String getStatus()
 	{
 		return status ;
 	}
 	public void setStatus(String newStatus)
 	{
 		status = newStatus ;
 	}
 	public int getCapacity()
 	{
 		return capacity ;
 	}
 	public String getUberId()
 	{
 		return uberId ;
 	}
}
class UberDriver
{
	public static void main(String [] args)
	{
		Uber uber = new Uber() ;
		uber.homeModule() ;
	}
}
class Passenger
{
	private String name ; //get set 
	private long contact ; //get set
	private String email ; //get set
	private String pickupLocation ; //get set
	private String dropLocation ; //get set
	private int seats ; //get set

	Passenger(String name , long contact , String email , String pickupLocation , String dropLocation , int seats)
	{
		super() ;
		this.name = name ;
		this.contact = contact ;
		this.email = email ;
		this.pickupLocation = pickupLocation ;
		this.dropLocation = dropLocation ;
		this.seats = seats ;
	}
	public String getName()
	{
		return name ;
	}
	public void setName(String newName)
	{
		this.name = newName ;
	}
	public long getContact()
	{
		return contact ;
	}
	public void setContact(long newContact)
	{
		this.contact = newContact ;
	}
	public String getEmail()
	{
		return email ;
	}
	public void setEmail(String newEmail)
	{
		this.email = newEmail ;
	}
	public String getPickupLocation()
	{
		return pickupLocation ;
	}
	public void setPickupLocation(String newPickupLocation)
	{
		this.pickupLocation = newPickupLocation ;
	}
	public String getDropLocation()
	{
		return dropLocation ;
	}
	public void setDropLocation(String newDropLocation)
	{
		this.dropLocation = newDropLocation ;
	}
	public int getSeats()
	{
		return seats ;
	}
	public void setSeats(int newSeats)
	{
		this.seats = newSeats ;
	}	

}
class Uber
{
	String [] stops = {"DECCAN" , "MANPA" , "SHIVAJINAGAR" , "SANGAMWADI" , "YERWADA"};
	int [] distance = {0 , 2 , 4 , 7 , 9};
	ArrayList<Cab> listCabs = new ArrayList<Cab>();
	Passenger passenger ;
	Cab currentCab ;
	{
		addPassenger();
	}

	{
		Cab cab1 = new Cab("MH-01-AA-1234" , "sedan" , new Driver("Ramesh Kumar" , 9874563210l));
		Cab cab2 = new Cab("MH-12-AA-1234" , "suv" , new Driver("Suresh Kumar" , 8974563210l));
		Cab cab3 = new Cab("MH-14-AA-1234" , "hatchback" , new Driver("Rajesh Kumar" , 5648563210l));
		Cab cab4 = new Cab("MH-16-AA-1234" , "muv" , new Driver("Mahesh Kumar" , 8264563210l));
		Cab cab5 = new Cab("MH-01-AA-1234" , "sedan" , new Driver("Hitesh Kumar" , 3546563210l));
		Cab cab6 = new Cab("MH-16-AA-1234" , "hatchback" , new Driver("Ganesh Kumar" , 8855563210l));
		listCabs.add(cab1);
		listCabs.add(cab2);
		listCabs.add(cab3);
		listCabs.add(cab4);
		listCabs.add(cab5);
		listCabs.add(cab6);	
	}
	public void addPassenger(){
		System.out.println("Passenger Details");
		System.out.print("Name :");
		String name = new Scanner(System.in).nextLine();
		System.out.print("Contact :");
		long contact = new Scanner(System.in).nextLong();
		System.out.print("Email :");
		String email = new Scanner(System.in).nextLine();
		System.out.print("Pickup Location :");
		String pickup = new Scanner(System.in).nextLine().toUpperCase();
		System.out.print("Drop Location :");
		String drop = new Scanner(System.in).nextLine().toUpperCase();
		System.out.print("Number of People :");
		int seats = new Scanner(System.in).nextInt();

		this.passenger = new Passenger(name , contact , email , pickup , drop , seats );
	}
	public void homeModule()
	{
		for(; ;)
		{
			System.out.println("\n WEL-COME \n");
			System.out.println("1. BOOK A RIDE ");
			System.out.println("2. CANCEL RIDE ");
			System.out.println("3. RIDE HISTORY");
			System.out.println("4. LOGOUT \n");
			System.out.println("Enter your response :");
			int response = new Scanner(System.in).nextInt();

			switch(response)
			{
				case 1 -> bookRide();
				case 2 -> cancelRide();
				case 3 -> rideHistory();
				case 4 -> {
					System.out.println("THANK YOU FOR USING UBER ");
					System.exit(0);
				}
			    default-> System.out.println("INVALID RESPONSE");
			}
		}
	}
	public void bookRide()
	{
		if(passenger==null){
			addPassenger();
		}
		System.out.println("\n BOOK-A-RIDE MODULE \n");
		for (Cab element : listCabs)
		{
			if(element.getStatus().equals("AVAIL") && passenger.getSeats()<=element.getCapacity())
			    element.getCabDetails();	
		}	
		System.out.println("\n Enter the uberId :");
		String uberId = new Scanner(System.in).next();
		boolean assump = false ;
		for(Cab ele : listCabs)
		{
			if(ele.getUberId().equals(uberId))
			{
				System.out.println("YOUR RIDE HAS BEEN CONFIRMED ");
				currentCab = ele ;
				assump = true ;
				System.out.println("YOUR RIDE DETAILS");
				ele.getCabDetails();
				System.out.println("Cab Number : "+ele.getCabNumber());
				ele.getDriver().getDriver();
				double fare = calculateFare(passenger.getPickupLocation(),passenger.getDropLocation());
				System.out.println("Pickup :"+passenger.getPickupLocation());
				System.out.println("Drop :"+passenger.getDropLocation());
				System.out.println("\n FARE is :"+fare+"rs \n");
				break;
			}
		}	
		if(!assump)
			System.out.println("\n INVAID UBER ID \n");
	}
	public double calculateFare(String pickup , String drop)
	{
		double fare = 0 ;
		int pickupIndex = -1 ;
		int dropIndex = -1 ;
		int indx = 0 ;
		for(String point : stops)
		{
			if(pickup.equals(point))
			{
				pickupIndex = indx ;
			}
			if(drop.equals(point))
			{
				dropIndex = indx;
			}
			indx++;
	    }
	    if(pickupIndex == -1 || dropIndex == -1)
	    {
	    	System.out.println("Invalid Location Entered");
	    	return 0;
	    }
	    if(dropIndex > pickupIndex)
		{
   			 fare = (distance[dropIndex] - distance[pickupIndex]) * 30;
		}
		else
		{
   			 fare = (distance[pickupIndex] - distance[dropIndex]) * 30;
		}
	    // fare = (distance[dropIndex]-distance[pickupIndex])*30;
	    	 return fare ;
	}
	public void cancelRide()
	{
		if(currentCab==null)
		{
			System.out.println("\n NO RIDE HAS BEEN BOOKED \n");
			return ;
		}
		System.out.println("\n CANCEL-A-RIDE MODULE \n");
		System.out.println("YOUR RIDE DETAILS ");
		currentCab.getCabDetails();
		System.out.println("Cab Number :"+ currentCab.getCabNumber());
		currentCab.getDriver().getDriver();

		System.out.println("DO YOU WANT TO CANCEL YOUR RIDE (YES/NO) : ");
		String resp = new Scanner(System.in).next();
		if(resp.equalsIgnoreCase("YES"))
		{
			System.out.println("YOUR RIDE HAS BEEN CACELLED");
			currentCab = null ;
			passenger = null;
		}	
	}
	public void rideHistory()
	{
		System.out.println("\n RIDE-HISTORY MODULE \n");
	}
}