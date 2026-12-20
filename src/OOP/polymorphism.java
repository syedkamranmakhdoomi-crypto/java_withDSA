package OOP;

public class polymorphism {
    public static class dog{
        void speak(){
            System.out.println("Bhau Bhau");
        }
    }
    public static class cat{
        void speak(){
            System.out.println("Meow Meow");
        }
    }
    public static class lion{
        void speak(){
            System.out.println("GRRRRR");
        }
    }
    public static class pikachu{
        void speak(){
            System.out.println("pika pika");
        }
    }
    public static class human{
        void speak(){
            System.out.println("Hello");
        }
    }

    public static void main(String[] args) {
        human h = new human();
        dog d = new dog();
        cat c = new cat();
        lion l = new lion();
        pikachu p = new pikachu();

        h.speak();
        d.speak();
        c.speak();
        l.speak();
        p.speak();
    }
}
