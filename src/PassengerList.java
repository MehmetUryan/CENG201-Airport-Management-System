public class PassengerList {
    //Her düğüm bi yolcu verisini ve bir sonraki düğüme olan bağlantıyı tutar
    private class Node {
        Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    //Head listenin ilk düğümünü gösterir, size ise yolcu sayısıdır
    private Node head;
    private int size;

    public PassengerList() {
        head = null;
        size = 0;
    }

    public void addPassenger(Passenger p) {
        //Bu kimlik numarasına sahip bir yolcunun zaten var olup olmadığını kontrol et varsa hata yazdır ve dur
        if (findPassenger(p.getPassengerID()) != null) {
            System.out.println("Error: Passenger with id: " + p.getPassengerID() + " already exists");
            return;
        }

        //Yeni bir düğüm oluştur ve listenin başına ekle
        Node newNode = new Node(p);
        newNode.next = head;
        head = newNode;
        size++;
    }

    //Kimlik numarasına göre bir yolcu arar bulunursa yolcuyu, bulunamazsa null döndürür
    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getPassengerID() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    //Verilen kimlik numarasına sahip yolcuyu siler yolcu silindiyse true bulunamadıysa false döndürür
    public boolean removePassenger(int id) {
        //Liste boşsa silinecek bir şey yoktur
        if (head == null) {
            return false;
        }
        //Yolcu ilk düğümse headi bir adım ileri taşımamız yeterlidir
        if (head.data.getPassengerID() == id) {
            head = head.next;
            size--;
            return true;
        }

        //prev her zaman currentın bir düğüm gerisinde kalır, böylece current silindikten sonra listeyi yeniden bağlayabiliriz
        Node prev = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.getPassengerID() == id) {
                //currentı atla, böylece zincirden kesilip çıkarılmış olur
                prev.next = current.next;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int getSize() {
        return size;
    }
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    //Bağlı listedeki yolcuları sıralama yapabilmek için diziye aktarır
    public Passenger[] toArray(){
        Passenger[] arr = new Passenger[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i] = current.data;
            current = current.next;
            i++;
        }
        return arr;
    }
}