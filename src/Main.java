public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1: Passenger List");
        //Yolcular için boş bir liste oluştur
        PassengerList list = new PassengerList();

        //Listeye yolcuları ekle
        System.out.println("Adding 5 passengers");

        //Her yeni yolcu listenin başına eklenir, böylece son eklenen yolcu ilk eklenen en sonda kalır
        list.addPassenger(new Passenger(124, "VF6371", "Mehmet Kaya", "Business", 4101));
        list.addPassenger(new Passenger(125, "VF6371", "Zuhal Yıldız", "Business", 4101));
        list.addPassenger(new Passenger(343, "VF4468", "Azra Deniz", "Economy", 7654));
        list.addPassenger(new Passenger(546, "VF4181", "Esin Cam", "First", 6395));
        list.addPassenger(new Passenger(423, "VF4181", "Ercan Cam", "First", 6395));
        list.printList();

        //Bir yolcuyu sil
        System.out.println("Removing passenger 343");
        if (list.removePassenger(343)){
            System.out.println("Passenger 343 removed");
        } else {
            System.out.println("Passenger 343 not found");
        }

        //findPassenger yolcu bulunamazsa null döndürür, bu yüzden yazdırmadan önce null kontrolü yapıyoruz
        System.out.println("Searching passenger 125");
        Passenger found = list.findPassenger(125);
        if (found != null){
            System.out.println("Found: " + found);
        } else {
            System.out.println("Passenger 125 not found");
        }

        //Son listeyi ekrana yazdır
        System.out.println("Final list (" + list.getSize() + " passengers)");
        list.printList();

        System.out.println("--------------------------------------------------------------------------------------------");

        System.out.println("Task 2: Boarding Queue");
        BoardingQueue queue = new BoardingQueue();
        long t = System.currentTimeMillis();
        queue.enqueue(new BoardingRequest(124, "VF6371",t));
        queue.enqueue(new BoardingRequest(125, "VF6371",t + 1000));
        queue.enqueue(new BoardingRequest(343, "VF4468",t + 2000));
        queue.enqueue(new BoardingRequest(546, "VF6461",t + 3000));
        queue.enqueue(new BoardingRequest(423, "VF8344",t + 4000));
        queue.enqueue(new BoardingRequest(612, "VF7561",t + 5000));
        queue.enqueue(new BoardingRequest(708, "VF1464",t + 6000));
        queue.enqueue(new BoardingRequest(819, "VF4358",t + 7000));
        queue.printQueue();

        System.out.println("Processing 3 requests");
        for (int i = 0; i < 3; i++){
            BoardingRequest processed = queue.dequeue();
            if (processed != null){
                System.out.println("Procesed:" + processed);
            }
        }
        System.out.println("Remaining queue: (" + queue.size() + "requests): ");
        queue.printQueue();

        System.out.println("--------------------------------------------------------------------------------------------");


        System.out.println("Task 3: Boarding Record Stack");
        BoardingStack stack = new BoardingStack();
        long t3 = System.currentTimeMillis();

        //Yığına 5 biniş kaydı ekle
        System.out.println("Adding 5 boarding records");
        stack.push(new BoardingRecord(124, "VF6371", t3));
        stack.push(new BoardingRecord(125, "VF6371", t3 + 1000));
        stack.push(new BoardingRecord(343, "VF4468", t3 + 2000));
        stack.push(new BoardingRecord(546, "VF6461", t3 + 3000));
        stack.push(new BoardingRecord(423, "VF8344", t3 + 4000));
        stack.printStack();

        //En üstteki kaydı silmedn kontrol et
        System.out.println("Most recent record (peek): " + stack.peek());

        //En üstten 2 kaydı çıkar
        System.out.println("Popping 2 records");
        for (int i = 0; i < 2; i++){
            BoardingRecord popped = stack.pop();
            if (popped != null){
                System.out.println("Popped: " + popped);
            }
        }

        //Yığında kalan kayıtları yazdır
        System.out.println("Remaining stack (" + stack.size() + " records)");
        stack.printStack();

        System.out.println("--------------------------------------------------------------------------------------------");

        System.out.println("Task 4: Integrated Airport Management System");
        AirportSystem airport = new AirportSystem();
        long t4 = System.currentTimeMillis();

        //Sisteme karışık bilet sınıflarında 10 yolcu ekle
        System.out.println("Adding 10 passengers");
        airport.addPassenger(new Passenger(124, "VF6371", "Mehmet Kaya", "Business", 4101));
        airport.addPassenger(new Passenger(343, "VF4468", "Azra Deniz", "Economy", 7654));
        airport.addPassenger(new Passenger(546, "VF4181", "Esin Cam", "First", 6395));
        airport.addPassenger(new Passenger(125, "VF6371", "Zuhal Yıldız", "Business", 4101));
        airport.addPassenger(new Passenger(612, "VF7561", "Ali Demir", "Economy", 7654));
        airport.addPassenger(new Passenger(423, "VF4181", "Ercan Cam", "First", 6395));
        airport.addPassenger(new Passenger(708, "VF1464", "Ayşe Çelik", "Economy", 7654));
        airport.addPassenger(new Passenger(819, "VF4358", "Can Arslan", "First", 6395));
        airport.addPassenger(new Passenger(904, "VF6371", "Zeynep Koç", "Business", 4101));
        airport.addPassenger(new Passenger(955, "VF4468", "Emre Şahin", "Economy", 7654));

        //Kuyruğa 5 biniş talebi ekle
        System.out.println("Adding 5 boarding requests");
        airport.addBoardingRequest(new BoardingRequest(124, "VF6371", t4));
        airport.addBoardingRequest(new BoardingRequest(125, "VF6371", t4 + 1000));
        airport.addBoardingRequest(new BoardingRequest(343, "VF4468", t4 + 2000));
        airport.addBoardingRequest(new BoardingRequest(546, "VF4181", t4 + 3000));
        airport.addBoardingRequest(new BoardingRequest(423, "VF4181", t4 + 4000));

        //Yığına 2 biniş kaydı ekle
        System.out.println("Adding 2 boarding records");
        airport.addBoardingRecord(new BoardingRecord(819, "VF4358", t4 - 2000));
        airport.addBoardingRecord(new BoardingRecord(904, "VF6371", t4 - 1000));

        //4 biniş talebini sırayla işle
        System.out.println("Processing 4 boarding requests");
        for (int i = 0; i < 4; i++) {
            airport.processBoardingRequest();
        }

        //Son sistem durumunu yazdır
        airport.printSystemState();

        //Yolcuları bilet sınıfına göre sıralayıp yazdır
        airport.sortPassengersByTicketClass();

        System.out.println("\n--- Extra Features ---");
        airport.filterByFlight("VF6371");
        airport.undoLastBoarding();

    }
}