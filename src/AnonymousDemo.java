interface Greeting {
    void sayHello();
}
public class AnonymousDemo {
    public static void main(String[] args) {
        Greeting g = new Greeting() {
            public void sayHello() {
                System.out.println("Hello! Welcome to Java programming");
            }
        };
        g.sayHello();
    }
}
