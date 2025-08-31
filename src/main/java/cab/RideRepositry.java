package cab;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideRepositry {
private Map<String,List<Ride>> userRides=new HashMap<String, List<Ride>>();

public void addUser(String userId,List<Ride> rides) {
	userRides.put(userId, rides);
}
public List<Ride> get(String user){
	return userRides.get(user);
}

}
