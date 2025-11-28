package client;

import compute.Compute;
import java.math.BigDecimal;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ComputePi {
    public static void main(String[] args) {
        try {
            String name = "Compute";
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Compute comp = (Compute) registry.lookup(name);

            // Calcular π con 25 dígitos
            Pi task = new Pi(25);
            BigDecimal pi = comp.executeTask(task);

            System.out.println("El valor de π es: " + pi);
        } catch (Exception e) {
            System.err.println("ComputePi exception:");
            e.printStackTrace();
        }
    }
}



