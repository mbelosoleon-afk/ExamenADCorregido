import java.io.*;
import java.util.ArrayList;

public class desserializar {
    public static ArrayList<Vehiculo> desserializarvehiculo(){
        ArrayList<Vehiculo> listado=null;
        try{
            BufferedInputStream des=new BufferedInputStream(new FileInputStream("Tablas.che"));
            ObjectInputStream che=new ObjectInputStream(des);
            listado=(ArrayList<Vehiculo>) che.readObject();



        }catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return listado;
    }
}