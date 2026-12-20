package CircualrLinkedList;

public class CircularlyLinkedList<E> {
private Node<E> tail;
private int size;

public CircularlyLinkedList() {
        tail=null;
        size=0;
    }
public int size(){
    return size;
}
public boolean isEmpty(){
    return size()==0;
}
public void addFirst(E data){
    if (isEmpty()) {
        Node<E> newNode = new Node(data, null);
        tail=newNode;
        newNode.setNext(tail);
    }
    else {
        Node<E> newNode=new Node(data,tail.getNext());
        tail.setNext(newNode);
    }
    size++;
}
public void addLast(E data){
    addFirst(data);
    tail=tail.getNext();

}
public E getFirst(){
    if (isEmpty())return null;
    return tail.getNext().getData();
}
public E getLast(){
        if (isEmpty())return null;
        return tail.getData();
    }
public E removeFirst(){
    if (isEmpty())return null;
    E delete=tail.getNext().getData();
    if(tail==tail.getNext())
        tail=null;
    else {
        tail.setNext(tail.getNext().getNext());

    }
    size--;
    return delete;
}
public void rotate(){
    if(tail!=null)
     tail=tail.getNext();

}
public E removeLast(){
    if (isEmpty())return null;
    E delete= tail.getData();
    if (tail==tail.getNext())
        tail=null;
    else {
        Node<E> temp=tail.getNext();
        while (temp.getNext()!=tail){
            temp=temp.getNext();
        }temp.setNext(tail.getNext());
        tail=temp;
    }
    size--;
    return delete;
}
public void display(){
    if (isEmpty())return;
    Node<E> temp=tail.getNext();
    do{
        System.out.print(temp.getData()+"-->");
        temp=temp.getNext();
    }while (temp!=tail.getNext());
    System.out.println("go first "+temp.getData());

}
class Node<E>{
 private E data;
 private Node<E> next;

     public Node(E data, Node<E> next) {
         this.data = data;
         this.next = next;
     }

     public E getData() {
         return data;
     }

     public void setData(E data) {
         this.data = data;
     }

     public Node<E> getNext() {
         return next;
     }

     public void setNext(Node<E> next) {
         this.next = next;
     }
 }
}

package CircualrLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist=new CircularlyLinkedList<>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addLast(30);
        clist.addLast(70);
        clist.addLast(40);  //  10 30 70
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());//10
        System.out.println(clist.getLast());//70
        clist.display(); // 10-->30-->70 --> go first 10
        clist.rotate();
        clist.display(); //  30-->70 -->10--> go first 30