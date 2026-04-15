// Local inner class

class Outer{
    int x=10;

    class inner{

        void display(){
        System.out.println("Inner Variable:" + x);
        }
    }

    public static void main(String[] args){
        Outer obj = new Outer();
        Outer.inner obj2 = obj.new inner();
        obj2.display();
    }
}