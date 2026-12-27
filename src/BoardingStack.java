public class BoardingStack {
    //Her düğüm bir biniş kaydını ve altındaki düğüme olan bağlantıyı tutar
    private class Node {
        BoardingRecord data;
        Node next;
        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

//Top yığının en üstündeki düğümü gösterir, size ise toplam kayıt sayısıdır
private Node top;
private int size;

public BoardingStack(){
    top = null;
    size = 0;
}

//Yeni bir biniş kaydını yığının en üstüne ekler
public void push(BoardingRecord record){
    Node newNode = new Node(record);
    //Yeni düğüm eski top düğümünü gösterir sonra top güncellenir
    newNode.next = top;
    top = newNode;
    size++;
    }

//Yığının en üstündeki kaydı çıkarır ve döndürür yığın boşsa null döner
public BoardingRecord pop(){
    if (top == null) {
        System.out.println("Stack is empty");
        return null;
        }
    //Çıkarılacak veriyi sakla ve top işaretçisini bir altta kaydır
    BoardingRecord removed = top.data;
    top = top.next;
    size--;
    return removed;
    }

//En üstteki kaydı silmeden sadece görüntüler
public BoardingRecord peek(){
    if (top == null){
        System.out.println("Stack is empty");
        return null;
        }
    return top.data;
    }

//Yığındaki tüm kayıtları en üstten en alta doğru ekrana yazdırır
public void printStack(){
    if (top == null){
        System.out.println("Stack is empty");
        return;
    }
    Node current = top;
    while (current != null){
        System.out.println(current.data);
        current = current.next;
        }
    }

//Yığının boş olup olmadığını kontrol eder
public boolean isEmpty(){
    return top == null;
    }

//Yığındaki toplam kayıt sayısını döndürür
public int size(){
    return size;
    }
}
