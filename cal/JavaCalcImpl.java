package cal;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class JavaCalcImpl extends UnicastRemoteObject implements JavaCalcInterface {
    public JavaCalcImpl() throws RemoteException {
        super();
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double sub(double a, double b) {
        return a - b;
    }

    public double mul(double a, double b) {
        return a * b;
    }

    public double div(double a, double b) {
        return a / b;
    }

    public double square(double a) {
        return a * a;
    }

    public double sin(double a) {
        return Math.sin(Math.toRadians(a));
    }

    public double cos(double a) {
        return Math.cos(Math.toRadians(a));
    }

    public double tan(double a) {
        return Math.tan(Math.toRadians(a));
    }

    public double asin(double a) {
        return Math.toDegrees(Math.asin(a));
    }

    public double acos(double a) {
        return Math.toDegrees(Math.acos(a));
    }

    public double atan(double a) {
        return Math.toDegrees(Math.atan(a));
    }
}
