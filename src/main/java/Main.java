public class Main {
    static void main() {
        FirebaseConnection.init();

        Window window1 = new Window(100, 200, 100, 1000, Window.UserType.SENDER);
        Window window2 = new Window(100, 200, 1000, 1000, Window.UserType.RECIPIENT);
//        Window window3 = new Window(200, 400);
    }
}
