package controller;

import java.util.Map;

public interface IUsuarioController {

    public String login(String username, String contrasena);

    public String register(String username, String contrasena,
            String nombre, String apellido, String correo, String telefono, String direccion);

    public String pedir(String username);
    
    public String modificar(String username, String nuevaContrasena,
            String nuevoNombre, String nuevoApellido, String nuevoCorreo,
            String nuevoTelefono, String nuevaDireccion);

    public String verStock(String username);

    public String devolverProductos(String username, Map<Integer, Integer> stock);

    public String eliminar(String username);

   
}
