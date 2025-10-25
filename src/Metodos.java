
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Metodos {
    public static ArrayList<Vehiculo> Visualizar(Connection conn) {
        String sql = "Select * from vehiculo";
        ArrayList<Vehiculo> leer=new ArrayList<>();
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            ResultSet filasModificadas=pstmt.executeQuery();
            System.out.println("Entrada :"+filasModificadas);

            while(filasModificadas.next()){
                Vehiculo v1=new Vehiculo(filasModificadas.getInt(1),filasModificadas.getString(2),filasModificadas.getString(3),filasModificadas.getInt(4),filasModificadas.getString(5));
                System.out.println("Resultado: "+ v1);
                leer.add(v1);
            }
        } catch (SQLException e) {
            System.out.println("Error en visualizar: "+e.getMessage());
        }
        return leer;
    }

    public static void inxertarvehiculo(Connection con, Vehiculo vehiculo){
        String sql = "insert into vehiculo (modelo, marca, ano,descripcion) values (?,?,?,?)";
        try {
            PreparedStatement insertar = con.prepareStatement(sql);
            insertar.setString(1,vehiculo.getModelo());
            insertar.setString(2,vehiculo.getMarca());
            insertar.setInt(3,vehiculo.getAno());
            insertar.setString(4,vehiculo.getDescripcion());
            insertar.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Fallo al insertar "+e.getMessage());
        }
    }

    public  static void Actualizar(java.sql.Connection conn,String nuevaDescripcion){
        String sql="UPDATE vehiculo SET modelo=?";
        try(PreparedStatement pstmt=conn.prepareStatement(sql)) {
            pstmt.setString(1,nuevaDescripcion);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void Eliminar(Connection con){
        String sql="Delete from vehiculo ";
        try{
            PreparedStatement borrar = con.prepareStatement(sql);
            borrar.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}