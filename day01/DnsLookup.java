import java.net.InetAddress;
public class DnsLookup {
    public static void main(String[] args) throws Exception {
        String[] hosts = args.length > 0 ? args : new String[] {"localhost"};
        for (String host : hosts) {
            long start = System.nanoTime();
            InetAddress[] addresses = InetAddress.getAllByName(host);
            long elapsed = (System.nanoTime() - start) / 1_000_000;

            System.out.println(host + " (" + elapsed + " ms)");
            for (InetAddress address : addresses) {
                System.out.println("  → " + address.getHostAddress());
            }
        }
    }
}
