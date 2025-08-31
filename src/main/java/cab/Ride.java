package cab;

public class Ride {
private double distance;
private int time;
private RideCategory rideCategory;
public Ride(double distance, int time, RideCategory rideCategory) {
	super();
	this.distance = distance;
	this.time = time;
	this.rideCategory = rideCategory;
}

public RideCategory getRideCategory() {
	return rideCategory;
}

public double getDistance() {
	return distance;
}

public int getTime() {
	return time;
}



}
