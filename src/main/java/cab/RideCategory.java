package cab;

public enum RideCategory {
    NORMAL(10, 1, 5),
    PREMIUM(15, 2, 20);

    private final int costPerKm;
    private final int costPerMinute;
    private final int minFare;

    RideCategory(int costPerKm, int costPerMinute, int minFare) {
        this.costPerKm = costPerKm;
        this.costPerMinute = costPerMinute;
        this.minFare = minFare;
    }

    public int getCostPerKm() {
        return costPerKm;
    }

    public int getCostPerMinute() {
        return costPerMinute;
    }

    public int getMinFare() {
        return minFare;
    }
}
