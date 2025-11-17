package rmiServer;

import rmiService.ConversionImpl;
import rmiService.IConversion;

import java.rmi.Remote;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // 1. Démarrer l'annuaire RMIRegistry sur le port 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println(">>> RMI Registry lancé sur le port 1099 ...");

            // 2. Créer une instance du service
            IConversion obj = new ConversionImpl();

            // 3. Publier l’objet dans l’annuaire
            registry.rebind("ConversionService", (Remote) obj);

            System.out.println(">>> Objet ConversionService bindé et serveur prêt !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
