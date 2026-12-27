public class Passenger {

    //Alanlar private tanımlanmıştır, böylece diğer sınıflar bunları doğrudan değiştiremez; yalnızca aşağıdaki getter metotları aracılığıyla okuyabilirler
    private int passengerID;
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;

    //Yeni bir yolcu oluşturulduğunda çalışır ve verilen bilgileri alanlarda saklar
    public Passenger(int passengerID, String flightNumber, String name, String ticketClass, int boardingGroup) {
        this.passengerID = passengerID;
        this.boardingGroup = boardingGroup;
        this.flightNumber = flightNumber;
        this.name = name;
        this.ticketClass = ticketClass;
    }

    //Diğer sınıfların private alanları okumasına izin verir
    public int getPassengerID() {
        return passengerID;
    }
    public int getBoardingGroup() {
        return boardingGroup;
    }
    public String getName() {
        return name;
    }
    public String getTicketClass() {
        return ticketClass;
    }
    public String getFlightNumber() {
        return flightNumber;
    }

    //Bir yolcunun nasıl yazdırılacağını tanımlar, böylece println nesnenin bellek adresi yerine okunabilir bir metin gösterir
    public String toString(){
        return "ID: " + passengerID + ", Name: " + name + ", Flight Number: " + flightNumber + ", Ticket Class: " + ticketClass + ", Boarding Group: " + boardingGroup;
    }
}
