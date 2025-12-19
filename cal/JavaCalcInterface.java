package cal;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface JavaCalcInterface extends Remote {
    public double add(double a, double b) throws RemoteException;

    public double sub(double a, double b) throws RemoteException;

    public double mul(double a, double b) throws RemoteException;

    public double div(double a, double b) throws RemoteException;

    public double square(double a) throws RemoteException;

    public double sin(double a) throws RemoteException;

    public double cos(double a) throws RemoteException;

    public double tan(double a) throws RemoteException;

    public double asin(double a) throws RemoteException;

    public double acos(double a) throws RemoteException;

    public double atan(double a) throws RemoteException;
}
