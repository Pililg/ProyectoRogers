package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import com.google.gson.Gson;
import beans.Usuario;
import connection.DBConnection;
import java.util.HashMap;
import java.util.Map;

public class UsuarioController implements IUsuarioController {

    @Override
    public String login(String username, String contrasena) {
        Gson gson = new Gson();
        DBConnection con = new DBConnection();
        String sql = "Select * from usuario where username = '" + username
                + "' and contrasena = '" + contrasena + "'";

        try {
            Statement st = con.getConnection().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String correo = rs.getString("correo");
                String telefono = rs.getString("telefono");
                String direccion = rs.getString("direccion");
                Usuario usuario = new Usuario(username, contrasena, nombre, apellido, correo, telefono, direccion);
                return gson.toJson(usuario);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            con.desconectar();
        }
        return "false";
    }

    @Override
    public String register(String username, String contrasena, String nombre, String apellido, String correo,
            String telefono, String direccion) {

        Gson gson = new Gson();

        DBConnection con = new DBConnection();
        String sql = "Insert into usuario values('" + username + "', '" + contrasena + "', '" + nombre
                + "', '" + apellido + "', '" + correo + "', '" + telefono + "', '" + direccion + "')";

        try {
            Statement st = con.getConnection().createStatement();
            st.executeUpdate(sql);

            Usuario usuario = new Usuario(username, contrasena, nombre, apellido, correo, telefono, direccion);

            st.close();

            return gson.toJson(usuario);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());

        } finally {
            con.desconectar();
        }

        return "false";

    }

    @Override
    public String pedir(String username) {

        Gson gson = new Gson();

        DBConnection con = new DBConnection();
        String sql = "Select * from usuario where username = '" + username + "'";

        try {

            Statement st = con.getConnection().createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                String contrasena = rs.getString("contrasena");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String correo = rs.getString("correo");
                String telefono = rs.getString("telefono");
                String direccion = rs.getString("direccion");

                Usuario usuario = new Usuario(username, contrasena,
                        nombre, apellido, correo, telefono, direccion);

                return gson.toJson(usuario);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            con.desconectar();
        }

        return "false";

    }

   @Override
public String modificar(String username, String nuevaContrasena,
        String nuevoNombre, String nuevoApellido,
        String nuevoCorreo, String nuevoTelefono, String nuevaDireccion) {

    DBConnection con = new DBConnection();
    
    String sql = "UPDATE usuario SET "
            + "contrasena = '" + nuevaContrasena + "', "
            + "nombre = '" + nuevoNombre + "', "
            + "apellido = '" + nuevoApellido + "', "
            + "correo = '" + nuevoCorreo + "', "
            + "telefono = '" + nuevoTelefono + "', "
            + "direccion = '" + nuevaDireccion + "' "
            + "WHERE username = '" + username + "'";

    try {
        Statement st = con.getConnection().createStatement();
        int rows = st.executeUpdate(sql);

        st.close();
        return rows > 0 ? "true" : "false";

    } catch (Exception ex) {
        System.out.println("Error en modificar(): " + ex.getMessage());
        return "false";
    } finally {
        con.desconectar();
    }
}
        @Override
        public String verStock(String username) {

        DBConnection con = new DBConnection();
            String sql = "Select id,count(*) as num_stock from compra where username = '"
                    + username + "' group by id;";

            Map<Integer, Integer> stock = new HashMap<Integer, Integer>();

            try {

                Statement st = con.getConnection().createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    int id = rs.getInt("id");
                    int num_stock = rs.getInt("num_stock");

                    stock.put(id, num_stock);
                }

                devolverProductos(username, stock);

                return "true";
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            } finally {
                con.desconectar();
            }

            return "false";

        }

        @Override
        public String devolverProductos(String username, Map<Integer, Integer> stock) {

        DBConnection con = new DBConnection();

        try {
            for (Map.Entry<Integer, Integer> producto : stock.entrySet()) {
                int id = producto.getKey();
                int num_stock = producto.getValue();

                String sql = "Update producto set stock = (Select stock + " + num_stock
                        + " from producto where id = " + id + ") where id = " + id;

                Statement st = con.getConnection().createStatement();
                st.executeUpdate(sql);

            }

            this.eliminar(username);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            con.desconectar();
        }
        return "false";
    }

    @Override
    public String eliminar(String username) {

        DBConnection con = new DBConnection();

        String sql1 = "Delete from compra where username = '" + username + "'";
        String sql2 = "Delete from usuario where username = '" + username + "'";

        try {
            Statement st = con.getConnection().createStatement();
            st.executeUpdate(sql1);
            st.executeUpdate(sql2);

            return "true";
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            con.desconectar();
        }

        return "false";
    }    
    
}


    

