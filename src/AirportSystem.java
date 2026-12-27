public class AirportSystem {
    //Sistemin iç ana veri yapısı: kayıtlı yolcular, bekleme kuyruğu, tamanlanan biniş yığını
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    public AirportSystem() {
        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();
    }
        //Sisteme yeni bir yolcu ekler
        public void addPassenger(Passenger passanger){
            passengerList.addPassenger(passanger);
        }

        //Biniş kuyruğuna yeni bir talep ekler
        public void addBoardingRequest(BoardingRequest request) {
            boardingQueue.enqueue(request);
        }

        //Biniş kayıt yığınına doğrudan bir kayıt ekler
        public void addBoardingRecord(BoardingRecord record){
            boardingStack.push(record);
        }

        //Kuyruktaki sıradaki biniş talebini alır yolcu kayıtlıysa binişi tamamlayıp yığına ekler
        public void processBoardingRequest(){
            if (boardingQueue.isEmpty()) {
                System.out.println("No boarding request to process");
                return;
            }
            //Fifo sırasıyla en öndeki talebi kuyruktan çıkar
        BoardingRequest req = boardingQueue.dequeue();
            Passenger p = passengerList.findPassenger(req.getPassengerID());

            if (p != null){
                //Yolcu kayıtlıysa tamamlanan biniş kaydı oluştur ve stackin üstüne ekle
                BoardingRecord record = new BoardingRecord(req.getPassengerID(), req.getFlightNumber(), System.currentTimeMillis());
                boardingStack.push(record);
                System.out.println("Processed boarding for: " + p.getName() + " (ID: " + req.getPassengerID() + ", Flight Number: " + req.getFlightNumber() + ")");
            } else {
                System.out.println("Passenger ID " + req.getPassengerID() + " not found, request skipped.");
            }
        }

        //Bilet sınıfına göre öncelik puanı döndürür (First en öncelikli, sonra Business, sonra Economy)
        private int getClassPriority(String ticketClass) {
            if (ticketClass.equalsIgnoreCase("First")) {
                return 1;
            } else if (ticketClass.equalsIgnoreCase("Business")) {
                return 2;
            } else if (ticketClass.equalsIgnoreCase("Economy")) {
                return 3;
            }
            return 4;
        }

        //Yolcuları bilet sınıfı önceliğine göre Insertion Sort ile sıralayıp ekrana yazdırır
        public void sortPassengersByTicketClass() {
            Passenger[] arr = passengerList.toArray();

            //Insertion Sort: her yolcuyu soldaki sıralı kısımda doğru yerine yerleştirir
            for (int i = 1; i < arr.length; i++) {
                Passenger key = arr[i];
                int j = i - 1;

                //Soldaki yolcunun öncelik sayısı daha büyükse (daha düşük öncelikliyse) bir sağa kaydır
                while (j >= 0 && getClassPriority(arr[j].getTicketClass()) > getClassPriority(key.getTicketClass())) {
                    arr[j + 1] = arr[j];
                    j--;
                }
                arr[j + 1] = key;
            }

            System.out.println("Passengers Sorted by Ticket Class (First -> Business -> Economy):");
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        }

        //Her bir veri yapısını ayrı ayrı yazdırmak için metotlar
        public void printPassengers() {
            System.out.println("Registered Passengers (" + passengerList.getSize() + ")");
            passengerList.printList();
        }

        public void printBoardingQueue() {
            System.out.println("Boarding Queue (" + boardingQueue.size() + ")");
            boardingQueue.printQueue();
        }

        public void printBoardingStack() {
            System.out.println("Boarding Stack (" + boardingStack.size() + ")");
            boardingStack.printStack();
        }

        //Tüm sistemin anlık durumunu tek seferde yazdırır
        public void printSystemState() {
            System.out.println("\n------------ Final System State ------------");
            printPassengers();
            printBoardingQueue();
            printBoardingStack();
            System.out.println("------------------------------------------------\n");
    }
    //En son tamamlanan biniş kaydını yığından çıkararak geri alır (Undo - LIFO)
    public void undoLastBoarding() {
        if (boardingStack.isEmpty()) {
            System.out.println("No boarding record to undo.");
            return;
        }
        BoardingRecord undone = boardingStack.pop();
        System.out.println("Undid last boarding: " + undone);
    }

    //Girilen uçuş numarasına ait yolcuları filtreleyip ekrana yazdırır
    public void filterByFlight(String flightNumber) {
        Passenger[] arr = passengerList.toArray();
        int count = 0;
        System.out.println("Passengers on flight " + flightNumber + ":");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getFlightNumber().equalsIgnoreCase(flightNumber)) {
                System.out.println(arr[i]);
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No passengers found for flight " + flightNumber);
        } else {
            System.out.println("Total passengers on " + flightNumber + ": " + count);
        }
    }
}