import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.util.AbstractList;

public class ImportarXML {
    public static void importarXML(Connection con){
        XMLOutputFactory n1=XMLOutputFactory.newFactory();
        try{
            XMLStreamWriter escritura=n1.createXMLStreamWriter(new FileWriter("vehiculos.xml"));
            AbstractList<Vehiculo> list = Metodos.Visualizar(con);
            int nVehiculo = 1;
            escritura.writeStartDocument();
            escritura.writeStartElement("Vehiculos");
            for (Vehiculo vehiculo:list){
                escritura.writeStartElement("vehiculo"+nVehiculo);
                escritura.writeAttribute("id",""+vehiculo.getId());
                escritura.writeStartElement("Modelo");
                escritura.writeCharacters(vehiculo.getModelo());
                escritura.writeEndElement();
                escritura.writeStartElement("Marca");
                escritura.writeCharacters(vehiculo.getMarca());
                escritura.writeEndElement();
                escritura.writeStartElement("Ano");
                escritura.writeCharacters(""+vehiculo.getAno());
                escritura.writeEndElement();
                escritura.writeStartElement("Descripción");
                escritura.writeCharacters("descripcion"+vehiculo.getDescripcion());
                escritura.writeEndElement();
                escritura.writeEndElement();
                nVehiculo++;
            }
            escritura.writeEndElement();
            escritura.close();
        } catch (XMLStreamException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}