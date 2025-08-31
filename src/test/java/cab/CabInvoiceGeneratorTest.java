package cab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class CabInvoiceGeneratorTest {

	@Test
	public void givenDistanceAndTime() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		assertEquals(55, c.calculateFare(5,5,RideCategory.NORMAL));
	}
	@Test
	public void givenLessDistance() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		assertEquals(5, c.calculateFare(0.1,1,RideCategory.NORMAL));
	}
	
	@Test
	public void multipleRides() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		Ride[] rides= {new Ride(5, 5,RideCategory.NORMAL),new Ride(0.1, 1,RideCategory.NORMAL)};
		assertEquals(60, c.calculateFare(rides));
		
	}
	
	@Test
	public void multipleRideInvoiceTest() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		Ride[] rides= {new Ride(5, 5,RideCategory.NORMAL),new Ride(0.1, 1,RideCategory.NORMAL)};
		double fare=c.calculateFare(rides);
		InvoiceSummary res=c.generateInvoice(rides);
		assertEquals(rides.length, res.getRidesCount());
		assertEquals(fare, res.getFare());
		assertEquals(fare/rides.length, res.getAvgFare());
		
	}
	@Test
	public void userInvoiceTest() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		RideRepositry r=new RideRepositry();
		r.addUser("user1", Arrays.asList(new Ride(5, 5,RideCategory.NORMAL),new Ride(0.1, 1,RideCategory.NORMAL)));
		InvoiceSummary res=c.generateInvoice(r,"user1");
		assertEquals(2, res.getRidesCount());
		assertEquals(60, res.getFare());
		assertEquals(30, res.getAvgFare());
		
	}
	@Test
	public void premiumRideTest() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		assertEquals(20, c.calculateFare(1, 1, RideCategory.PREMIUM));
	}
	
	@Test
	public void mixOfRides() {
		CabInvoiceGenerator c=new CabInvoiceGenerator();
		List<Ride> rides=Arrays.asList(new Ride(5, 5, RideCategory.NORMAL),new Ride(5, 5, RideCategory.PREMIUM));
		assertEquals(140, c.calculateFare(rides));
	}
}
