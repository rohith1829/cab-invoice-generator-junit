package cab;

public class InvoiceSummary {
private int ridesCount;
private double fare;
private double avgFare;
public InvoiceSummary(int ridesCount, double fare, double avgFare) {
	
	this.ridesCount = ridesCount;
	this.fare = fare;
	this.avgFare = avgFare;
}
@Override
public String toString() {
	return "InvoiceSummary [ridesCount=" + ridesCount + ", fare=" + fare + ", avgFare=" + avgFare + "]";
}
public int getRidesCount() {
	return ridesCount;
}
public double getFare() {
	return fare;
}
public double getAvgFare() {
	return avgFare;
}

}
