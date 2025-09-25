public class SocketAdapter implements EuropeanSocket {
    private AmericanSocket americanSocket;

    public SocketAdapter(AmericanSocket americanSocket) {
        this.americanSocket = americanSocket;
    }

    @Override
    public void supplyPower220V() {
        System.out.println("Адаптер преобразует 220V → 110V");
        americanSocket.supplyPower110V();
    }
}
