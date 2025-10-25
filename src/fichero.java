import java.io.*;
import java.util.ArrayList;

public class fichero {
    public static void input(ArrayList<Vehiculo> listado) throws IOException {
        BufferedOutputStream salida=new BufferedOutputStream(new FileOutputStream("ADrchivo.txt"));
        DataOutputStream des=new DataOutputStream(salida);
        for (Vehiculo vehiculo:listado){
            des.writeUTF(vehiculo.toString());
        }
        des.close();
    }
}