public class Phone {
    public void charge(EuropeanSocket socket) {
        System.out.println("Телефон подключён к розетке...");
        socket.supplyPower220V();
        System.out.println("Телефон заряжается");
    }
}
