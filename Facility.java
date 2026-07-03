public class Facility {

    int facilityId;
    String name;
    String type;
    boolean availability;

    public Facility(int facilityId, String name, String type, boolean availability) {
        this.facilityId = facilityId;
        this.name = name;
        this.type = type;
        this.availability = availability;
    }

    public int getFacilityId() {return facilityId;}
    public void setFacilityId(int facilityId) {this.facilityId = facilityId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getType() {return type;}
    public void setType(String type) {this.type = type;}

    public boolean isAvailability() {return availability;}
    public void setAvailability(boolean availability) {this.availability = availability;}

}

