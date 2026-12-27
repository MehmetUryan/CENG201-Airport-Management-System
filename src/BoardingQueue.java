public class BoardingQueue {
    //Her düğüm bir biniş talebini ve bir sonraki düğüme olan bağlantıyı tutar
    private class Node {
        BoardingRequest data;
        Node next;
        Node(BoardingRequest data){
            this.data = data;
            this.next = null;
        }
    }

    // head kuyruğun başını, tail sonunu gösterir; size ise kuyruktaki talep sayısıdr
    private Node head;
    private Node tail;
    private int size;

    public BoardingQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    //Yeni bir biniş talebini kuyruğun sonuna ekler
    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);
        //Kuyruk boşsa hem baş hem son yeni düğümü gösterir
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            //Kuyruk doluysa son düğümün arkasına ekle ve taili güncelle
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    //Kuyruktaki tüm talepleri baştan sona ekrana yazdırır
    public void printQueue(){
        if (head == null){
            System.out.println("Queue is empty.");
            return;
        }
        Node current =  head;
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }

    //Kuyruğun başındaki talebi çıkarır ve döndürür, kuyruk boşsa null döner
    public BoardingRequest dequeue() {
        if (head == null) {
            System.out.println("Queue is empty");
            return null;
        }
        //Çıkarılacak veriyi sakla ve headi bir adım ileri taşı
        BoardingRequest removed = head.data;
        head = head.next;
        //Son elemanda çıkarıldıysa taili de null yap
        if (head == null){
            tail = null;
        }
        size--;
        return removed;
    }
    //Kuyruğun boş olup olmadığını kontrol eder
    public boolean isEmpty(){
        return head == null;
    }
    //Kuyruktaki toplam talep sayısını döndürür
    public int size(){
        return size;
    }
}