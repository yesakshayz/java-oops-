





class Room {
    int length;
    int breadth;
    void getValue(int l, int b) {
        length = l;
        breadth = b;
    }
}
public class Ghor {
    public static void main(String[] args) {
        Room r = new Room();
        r.getValue(10, 5);
        int area = r.length * r.breadth;
        System.out.println("Length = " + r.length);
        System.out.println("Breadth = " + r.breadth);
        System.out.println("Area of Room = " + area);
    }
}