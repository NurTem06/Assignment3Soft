public class Main {
    public static void main(String[] args) {
        Phone phone = new Phone();
        EuropeanSocket euSocket = new EuropeanSocketImpl();
        System.out.println("v1: Европейская розетка");
        phone.charge(euSocket);
        AmericanSocket usSocket = new AmericanSocketImpl();
        System.out.println("v2: Американская розетка напрямую (не подключается)");
        EuropeanSocket adapter = new SocketAdapter(usSocket);
        System.out.println("v3: Американская розетка через адаптер");
        phone.charge(adapter);
    }
}
