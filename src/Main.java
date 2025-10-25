import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        Connection con = conexion.Conexion();
        System.out.println(con);


        MetodosTienda.eliminarVehiculos(con);
        Metodos.Eliminar(con);


        ArrayList<Vehiculo> listaV = new ArrayList<>();
        listaV.add(new Vehiculo("Mustang","Ford",2021,"Deportivos americanos icónicos."));
        listaV.add(new Vehiculo("Model S","Tesla",2023,"Sedán eléctrico de luxo con gran autonomía."));
        listaV.add(new Vehiculo("Civic","Honda",2020,"Compacto de gran fiabilidade."));
        listaV.add(new Vehiculo("Corvette","Chevrolet",2022,"Deportivo americano con motor V8."));
        listaV.add(new Vehiculo("Prius","Toyota",2022,"Híbrido de baixo consumo e ecolóxico."));

        for (Vehiculo vehiculo:listaV){
            Metodos.inxertarvehiculo(con,vehiculo);
        }

        ImportarXML.importarXML(con);
        ArchivoSerializado.serializarVehiculos(con);

        listaV = Metodos.Visualizar(con);
        MetodosTienda.inxertarvehiculo(con,new Inventario(listaV.get(0).getId(),25000,30000,10));
        MetodosTienda.inxertarvehiculo(con,new Inventario(listaV.get(1).getId(),40000,50000,12));
        MetodosTienda.inxertarvehiculo(con,new Inventario(listaV.get(2).getId(),18000,22000,5));
        MetodosTienda.inxertarvehiculo(con,new Inventario(listaV.get(3).getId(),60000,70000,8));
        MetodosTienda.inxertarvehiculo(con,new Inventario(listaV.get(4).getId(),25000,30000,6));

        System.out.println("OFERTAS COCHES");
        ArrayList<Inventario> listI = MetodosTienda.leerVehiculos(con);

        for (Inventario inventario:listI){
            inventario.setPorcentaxeOferta(inventario.getPorcentaxeOferta()+15);
            MetodosTienda.actualizarVehiculo(con,inventario.getId(),inventario);
        }

        System.out.println("Prezo Fort: "+(listI.getFirst().getPrezoV()*listI.getFirst().getPorcentaxeOferta()/100));

        listaV = desserializar.desserializarvehiculo();

        for (Vehiculo vehiculo:listaV){
            System.out.println(vehiculo);
        }
        fichero.input(listaV);
    }
}