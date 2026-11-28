package task3;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
class SportsFacility {

    enum FacilityType{
        COURT,
        PITCH,
    }
    public int ID;
    public String location;
    public FacilityType type;
    public int capacity;
    public ArrayList<LocalDate> slots = new ArrayList<>();
}   

class Pitch extends SportsFacility {

    boolean hasFloodlights;
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(ID).append("\n");
        sb.append("Location: ").append(location).append("\n");
        sb.append("Type: ").append(type).append("\n");
        sb.append("Capacity: ").append(capacity).append("\n");
        sb.append((hasFloodlights) ? "Has FloodLights" : "FloodLights Unavailable").append("\n");

        return sb.toString();
    }
}

class Court extends SportsFacility {

    boolean isIndoor;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(ID).append("\n");
        sb.append("Location: ").append(location).append("\n");
        sb.append("Type: ").append(type).append("\n");
        sb.append("Capacity: ").append(capacity).append("\n");
        sb.append((isIndoor) ? "Indoor" : "Outside").append("\n");

        return sb.toString();
    }
}
class User{
    String name;
    String password;
    String email;
}
class Student extends User{
    
}

class Staff extends User{
    
    
}


class Booking{
    
}

public class Task3 {
    Court[] courtFacilities = new Court[6];
    Pitch[] pitchFacilities = new Pitch[3];

    public static void main(String[] args) {
        
        
    }
    
    static void loadData(){
        
    }

}
