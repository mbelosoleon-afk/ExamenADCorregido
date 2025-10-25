import java.io.*;
import java.sql.Connection;
import java.util.ArrayList;

public class ArchivoSerializado {
    public static void serializarVehiculos(Connection con){
        try {
            ArrayList<Vehiculo> list=Metodos.Visualizar(con);
            BufferedOutputStream red=new BufferedOutputStream(new FileOutputStream("Tablas.che"));
            ObjectOutputStream copiar=new ObjectOutputStream(red);
            copiar.writeObject(list);
            copiar.close();
            red.close();
        } catch (FileNotFoundException e){
            System.out.println("Error en archivo "+e.getMessage());
        } catch (IOException e){
            System.out.println("Error e entrada "+e.getMessage());
        }
    }
}