public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Задание № 1: Аннотации и Reflection API ===");
            MyClass myClass = new MyClass();
            Invoker.invokeAnnotatedMethods(myClass);

            System.out.println("\n=== Задание № 2: Работа с файловой системой (java.nio.file) ===");
            FileSystemTask.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
