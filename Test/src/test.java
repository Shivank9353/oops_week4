
interface test {
    int square();
}
class Arithmetic implements test{
    private final int a;
    public Arithmetic(int a){
        this.a = a;
    }

    @Override
    public int  square() {
        return a*a;
    }
}
class Outer{
    public void display(){
        System.out.println("outer");
    }
    static class Inner{
        public void display(){
            System.out.println("inner");
        }
    }
}
class Point{
    private int x;
    private int y;

    public Point(){
        x = 0;
        y = 0;

    }
    public Point(int x,int y){
        this.x = x;
        this.y =y;


    }
    public void setX(int x){
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
    public void setXY(int x,int y){
        this.x = x;
        this.y =y;
    }
    public void display(){
        System.out.println("x = "+ x + "," + "y = "+ y);
    }
}
class Box{
    protected int length;
    protected int breadth;


    public Box(int length,int breadth){
        this.length = length;
        this.breadth = breadth;
    }
    public int area(){
        return length*breadth;
    }


}
class Box3d extends Box{
    private final int height;

    Box3d(int length, int breadth, int height) {
        super(length,breadth);
        this.height = height;
    }
    public int volume(){
        return length*breadth*height;
    }
}
class ToTest{
    public static void main(String[] args) {

        Arithmetic aa = new Arithmetic(5);
        System.out.println("Square = "+aa.square());
        Outer outer = new Outer();
        outer.display();
        Outer.Inner inner = new Outer.Inner();
        inner.display();
        Box3d box = new Box3d(3,4,5);
        System.out.println(box.area());
        System.out.println(box.volume());
        Box b1 = new Box(6,7);
        System.out.println(b1.area());

        Point p = new Point(10,20);
        p.display();
        p.setXY(30,40);
        p.display();




    }


}

