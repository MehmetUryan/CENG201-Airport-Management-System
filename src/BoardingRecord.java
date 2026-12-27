public class BoardingRecord {
    //Alanlarr private tanımlanmıştır, diğer sınıflar doğrudan değiştirilemez sadece getter metotlarıyla okur.
    private int passengerID;
    private String flightNumber;
    private long requestTime;

    //Yeni bir biniş kaydı oluşturulduğunda çalışır ve bilgileri alanlarda tutar
    public BoardingRecord(int passengerID, String flightNumber, long requestTime){
        this.passengerID = passengerID;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    //Diğer sınıfların private alanları okumasına izin verir

    public int getPassengerID() {
        return passengerID;
    }
    public String getFlightNumber(){
        return flightNumber;
    }
    public long getRequestTime(){
        return requestTime;
    }

    //Biniş kaydının ekrana okunabilir bir şekilde yazdırılmasını sağlar
    public String toString(){
        return "Passenger ID: " + passengerID + ", Flight Number: " + flightNumber + ", Request Time: " + requestTime;
    }
}
