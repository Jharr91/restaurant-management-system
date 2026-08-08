public class Table {
private String tableId;
private String status;
private int seats;

public Table(String tableId, String status, int seats) {
    this.tableId = tableId;
    this.status = status;
    this.seats = seats;
}

public String getTableId() {
    return tableId;
}

public String getStatus() {
    return status;
} // Returns the table status

public int getseats() {
    return seats;
} // Returns number of seats

public void setStatus(String status) {
    this.status = status; // Set statuses like OPEN, OCCUPIED, DIRTY
}

public void setSeats(int seats) {
    this.seats = seats;
} // Updates the number of seats
}
