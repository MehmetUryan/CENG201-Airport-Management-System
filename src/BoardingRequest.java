public class BoardingRequest {
    //Alanlar private tanımlanmıştır, böylece diğer sınıflar bunları doğrudan değiştiremez yalnızca aşağıdaki getter metotlarıyla okuyabilirler
    private int passengerID;
    private String flightNumber;
    private long requestTime;

    //Yeni bir biniş talebi oluşturulduğunda çalışır ve verilen bilgileri alanlarda saklar
    public BoardingRequest(int passengerID, String flightNumber, long requestTime) {
        this.passengerID = passengerID;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    //Diğer sınıfların private alanları okumasına izin verir
    public int getPassengerID(){
        return passengerID;
    }
    public String getFlightNumber(){
        return flightNumber;
    }
    public long getRequestTime(){
        return requestTime;
    }

    //Biniş talebinin nasıl yazdıralacağını tanımlar, böylece println bellek adresi yerine okunabilir bir metin gösterir
    public String toString(){
        return "Passenger ID: " + passengerID + ", Flight: " + flightNumber + ", Request Time: " + requestTime;
    }
}
