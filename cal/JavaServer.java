package cal;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class JavaServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1199);
            JavaCalcImpl rmiObj = new JavaCalcImpl();
            registry.rebind("JavaCalcService", rmiObj);
            System.out.println("JavaCalculator Server active on Port 1199");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
