public class Main {
    public static void main(String[] args) {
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

        System.out.println("Task 2");
        BoardingQueue queue = new BoardingQueue();
        queue.enqueue(new BoardingRequest(124, "VF6371",System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(125, "VF6371",System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(343, "VF4468",System.currentTimeMillis()));
        
        queue.printQueue();

        System.out.println("Processing 3 requests");
        for (int i = 0; i < 3; i++){
            BoardingRequest processed = queue.dequeue();
            if (processed != null){
                System.out.println("Procesed:" + processed);
            }
        }
        System.out.println("Remaining queue: (" + queue.size() + "requests");
        queue.printQueue();
    }
}