package beans;

import java.math.BigDecimal;
import java.sql.Date;

public class Compra {

    private int id;
    private String username;
    private Date fecha;
    private BigDecimal total;

    public Compra(int id, String username, Date fecha, BigDecimal total) {
        this.id = id;
        this.username = username;
        this.fecha = fecha;
        this.total = total;
    }

    public Compra(int id, String nombre, Date fechaCompra, BigDecimal total, String descripcion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Compra{" + "id=" + id + ", username=" + username + ", fecha=" + fecha + ", total=" + total + '}';
    }
    
    
}
