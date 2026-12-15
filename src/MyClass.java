public class MyClass {

    // --- Открытые методы (public) ---
    @Repeat(times = 2) // Не должен вызываться в Invoker по условию задачи
    public void publicMethod1() {
        System.out.println("Вызван publicMethod1");
    }

    public void publicMethod2(String text) {
        System.out.println("Вызван publicMethod2: " + text);
    }

    public int publicMethod3(int a, int b) {
        return a + b;
    }

    // --- Защищённые методы (protected) ---
    @Repeat(times = 2)
    protected void protectedMethod1() {
        System.out.println("Вызван protectedMethod1");
    }

    @Repeat(times = 3)
    protected void protectedMethod2(String message) {
        System.out.println("Вызван protectedMethod2 с сообщением: " + message);
    }

    protected void protectedMethod3() {
        System.out.println("Вызван protectedMethod3 (без аннотации)");
    }

    // --- Закрытые методы (private) с параметрами ---
    @Repeat(times = 2)
    private void privateMethod1(String name, int age) {
        System.out.println("Вызван privateMethod1: имя = " + name + ", возраст = " + age);
    }

    @Repeat(times = 4)
    private void privateMethod2(double number) {
        System.out.println("Вызван privateMethod2: число = " + number);
    }

    private void privateMethod3(boolean flag) {
        System.out.println("Вызван privateMethod3 (без аннотации): флаг = " + flag);
    }
}
