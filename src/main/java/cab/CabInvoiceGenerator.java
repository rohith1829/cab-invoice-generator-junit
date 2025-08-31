package cab;

import java.util.List;

public class CabInvoiceGenerator {

	public double calculateFare(double distance, double time,RideCategory rc) {
		double fare=distance*rc.getCostPerKm()+time*rc.getCostPerMinute();
		
		return Math.max(fare, rc.getMinFare());
	}

	public double calculateFare(Ride[] rides) {
		double fare=0;
		for(Ride ride:rides) {
			fare+=calculateFare(ride.getDistance(), ride.getTime(),ride.getRideCategory());
		}
		return fare;
	}

	public InvoiceSummary generateInvoice(Ride[] rides) {
		double fare=calculateFare(rides);
		InvoiceSummary is=new InvoiceSummary(rides.length, fare, fare/rides.length);
		return is;
		
	}

	public InvoiceSummary generateInvoice(RideRepositry r,String user) {
		double fare=0;
		List<Ride> rides=r.get(user);
		for(Ride ride:rides) {
			fare+=calculateFare(ride.getDistance(), ride.getTime(),ride.getRideCategory());
		}
		return new InvoiceSummary(rides.size(), fare, fare/rides.size());
	}

	public double calculateFare(List<Ride> rides) {
		double fare=0;
		for(Ride ride:rides) {
			fare+=calculateFare(ride.getDistance(), ride.getTime(),ride.getRideCategory());
		}
		return fare;
		
	}
	
	

}
