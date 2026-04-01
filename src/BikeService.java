import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
public class BikeService {
private boolean isRegisteredUser;
private String emailAddress;
private String location;
private String bikeID;
private LocalDateTime tripStartTime;
private boolean locationValid;
Scanner scanner = new Scanner(System.in);
 UserRegistration userRegistration = new UserRegistration();

BikeRental(){
    UserRegistration userRegistration = new UserRegistration();
}
private ActiveRental activeRental;
public void simulateApplicationInput(){
    System.out.println(" This is the simulation of the e-bike rental process.");
    isRegisteredUser = scanner.nextBoolean();
    emailAddress = scanner.nextLine();
    location = scanner.nextLine();
    System.out.println(" Simulating the analysis of the rental request.");
    bikeID=analyseRequest(isRegisteredUser, emailAddress, location);
    if(locationValid !=true){
        return;
    }
    System.out.println(" Displaying the active rentals");
    viewActiveRentals();
    System.out.println(" Simulating the end of the trip…");
    removeTrip(bikeID);
    System.out.println("Displaying the active rentals after trip end…");
    viewActiveRentals();
}
private void validateLocation(String location){
   
    for(Bike bike: BikeDatabase.bikes){
        if(bike.getLocation().equals(location)){
            System.out.println("a bike is available at this location.");
            locationValid = true;
            return bike.getBikeId();
        }

    }
            System.out.println(" Sorry, no bikes are available at the location you requested. Please try again later.");
     
        
    }
private void reserveBike(String bikeID){
    if(bikeID != null){
    for(Bike bike: BikeDatabase.bikes){
        if(bike.getBikeId().equals(bikeID)){
        tripStartTime = LocalDateTime.now();
        setIsAvailable(false);
        setLastUsedTime(tripStartTime);
        System.out.println(" Reserving the bike with the (bikeID). Please following the on-screen instructions to locate the bike and start your pleasant journey.");
        ActiveRental activeRental = new ActiveRental(bikeID, emsiAddress,tripStartTime);
        activeRentalsList.add(activeRental);
        return;

    }
    }
}else{
    System.out.println("Sorry, we’re unable to reserve a bike at this time. Please try again later");
}
}
private void removeTrip(String bikeID){
   Iterator<ActiveRental> it = activeRentalsList.iterator;
   while (it.hasNext()) {
       ActiveRental activeRental = it.next();
       if (activeRental.getBikeID().equals(bikeID)) {
           it.remove();
       }
   }
  for(Bike bike: BikeDatabase.bikes){
        if(bike.getBikeId().equals(bikeID)){
            setIsAvailability(true);
            setLastUseredTime(LocalDateTime.now());
            System.out.println(" Your trip has ended. Thank you for riding with us");
            break;

}

   }
}
}
