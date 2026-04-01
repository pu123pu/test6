public class RentalService {
   List<ActiveRental> activeRentalsList = new LinkedList<>();
private void viewActiveRentals(){
    if (activeRentalsList==null) {
        System.out.println("No active rentals at the moment.");
    }else{
        for(ActiveRental activeRental: activeRentalsList){
            System.out.println(activeRental.toString());
        }
    }
}
}
