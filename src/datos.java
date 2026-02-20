
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.CallableStatement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.sql.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author BRAYAN
 */
public class datos {
    
    int id;
    String nombre;
    String apellido;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public void InsertarDatos(){
        
    }
    
    /*Registrar*/
    public void InsertarDatos (JTextField paramnombre, JTextField paramapellido){
        
        setNombre(paramnombre.getText());
        setApellido(paramapellido.getText());
        
        cconexion objetoconexion = new cconexion();
        
        String consulta ="insert into datos (nombre,apellido) values (?,?);";
        
        try {
            
            CallableStatement cs = objetoconexion.getConnection().prepareCall(consulta);
            
            cs.setString(1, getNombre());
            cs.setString(2, getApellido());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se registro correctamente el empleado");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se registro correctamente el empleado, error "+e.toString());
        }
    }
    
    /*Mostar*/
    public void MostarDatos(JTable paramtablatotalempleados){
        
        cconexion objetoconexion = new cconexion();
        
        DefaultTableModel modelo = new DefaultTableModel();
        
        TableRowSorter<TableModel> OrdenarTabla= new TableRowSorter<TableModel>(modelo);
        paramtablatotalempleados.setRowSorter(OrdenarTabla);
        
        String sql="";
        
        modelo.addColumn("id");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        
        paramtablatotalempleados.setModel(modelo);
        
        sql ="select * from datos;";
        
        String[] datos = new String[3];
        Statement st;
        
        try {
            st= objetoconexion.getConnection().createStatement();
            
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                
                datos[0]=rs.getString(1);
                datos[1]=rs.getString(2);
                datos[2]=rs.getString(3);
                
                modelo.addRow(datos);
            }
            
            paramtablatotalempleados.setModel(modelo);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros, error: "+ e.toString());
        }
        
        
    }
    
    /*Seleccionar*/
    public void SeleccionarEmpleados(JTable paramTablaEmpleados, JTextField paramId, JTextField paramNombre, JTextField paramApellido){
        
        try {
            int fila = paramTablaEmpleados.getSelectedRow();
            
            if (fila >=0) {
                
                paramId.setText((String) (paramTablaEmpleados.getValueAt(fila, 0).toString()));
                paramNombre.setText((String) (paramTablaEmpleados.getValueAt(fila, 1).toString()));
                paramApellido.setText((String) (paramTablaEmpleados.getValueAt(fila, 2).toString()));
            }
            
            else
            {
                JOptionPane.showMessageDialog(null,"Fila no seleccionada");
            }
        } catch (Exception e) {
            
                JOptionPane.showMessageDialog(null,"Error de seleccion error: "+ e.toString());
        }
    }
    
    /*Modificar*/
    public void ModificarEmpleados (JTextField paramId, JTextField paramNombre, JTextField paramApellido){
        
        setId(Integer.parseInt(paramId.getText()));
        setNombre(paramNombre.getText());
        setApellido(paramApellido.getText());
        
        cconexion objetoconexion = new cconexion();
        
        String consulta = "update datos set datos.nombre = ? , datos.apellido = ? where datos.id=?;";
        
        try {
            
            CallableStatement cs = objetoconexion.getConnection().prepareCall(consulta);
            
            cs.setString(1, getNombre());
            cs.setString(2, getApellido());
            cs.setInt(3, getId());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Modificacion exitosa");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se modifico error: "+ e.toString());
        }
    }
    
    /*Eliminacion*/
    public void EliminarEmpleados (JTextField paramId){
        
        setId(Integer.parseInt(paramId.getText()));
        
        cconexion objetoconexion = new cconexion();
        
        String consulta = "delete from datos where datos.id=?;";
        
        try { 
            CallableStatement cs = objetoconexion.getConnection().prepareCall(consulta);
            cs.setInt(1, getId());
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se elimino correctamente el empleado");
            
        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(null, "No se pudo eliminar error: "+ e.toString());
        }
    }
}
