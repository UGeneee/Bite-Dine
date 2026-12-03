package Models;

public class Guest {

    private String name;
    private String contactNo;
    private int partySize;
    private String arrivalTime;
    private String status;

    public Guest(String name, String contactNo, int partySize,
            String arrivalTime, String status) {

        this.name = name;
        this.contactNo = contactNo;
        this.partySize = partySize;
        this.arrivalTime = arrivalTime;
        this.status = status;
    }

    // get guest information
    public String getName() {
        return name;
    }

    public String getContactNo() {
        return contactNo;
    }

    public int getPartySize() {
        return partySize;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    // update guest status
    public void setStatus(String status) {
        this.status = status;
    }
}