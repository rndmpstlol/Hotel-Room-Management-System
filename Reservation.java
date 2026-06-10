import java.time.LocalDate;

public class Reservation {
   private String name;
   private String phoneNumber;
   private String email;
   private int pax;
   private LocalDate checkInDate;
   private LocalDate checkOutDate;
   private int nights;
   private String roomType;
   private String roomNumber;
   private String reservationId;
   private String paidStatus;
   
   // Constructor 
   public Reservation (String name, String phoneNumber, String email, int pax, LocalDate checkInDate, 
                       LocalDate checkOutDate, int nights, String roomType, String roomNumber) {
                       
      this.name = name;
      this.phoneNumber = phoneNumber;
      this.email = email;
      this.pax = pax;
      this.checkInDate = checkInDate;
      this.checkOutDate = checkOutDate;
      this.nights = nights;
      this.roomType = roomType;
      this.roomNumber = roomNumber;
      this.reservationId = "PENDING";
      this.paidStatus = "UNPAID";
   }
   
   // Accessors / Getters
   public String getName() { return name; }
   public String getPhoneNumber() { return phoneNumber; }
   public String getEmail() { return email; }
   public int getPax() { return pax; }
   public LocalDate getCheckInDate() { return checkInDate; }
   public LocalDate getCheckOutDate() { return checkOutDate; }
   public int getNights() { return nights; }
   public String getRoomType() { return roomType; }
   public String getRoomNumber() { return roomNumber; }
   public String getReservationId() { return reservationId; }
   public String getPaidStatus() { return paidStatus;}

   // Mutators / Setters
   public void setName(String name) { this.name = name; }
   public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
   public void setEmail(String email) { this.email = email; }
   public void setPax(int pax) { this.pax = pax; }
   public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
   public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
   public void setNights(int nights) { this.nights = nights; }
   public void setRoomType(String roomType) { this.roomType = roomType; }
   public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
   public void setReservationId(String reservationId) { this.reservationId = reservationId; }
   public void setPaidStatus(String paidStatus) { this.paidStatus = paidStatus; }
}