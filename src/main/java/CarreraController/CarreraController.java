package CarreraController;

import com.mycompany.controldeasistencia.Carrera;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.CarrerasModel;

public class CarreraController {

    CarrerasModel carreraModel;

    public CarreraController() {
        this.carreraModel = new CarrerasModel();
    }

    public void llenarTabla(JTable tabla) {
        List<Carrera> carreras = carreraModel.listar();

        DefaultTableModel datosTabla = new DefaultTableModel();
        datosTabla.addColumn("ID");
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Campus");
        datosTabla.addColumn("Telefono");

        if (carreras != null) {
            for (Carrera c : carreras) {
                datosTabla.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getCampus(),
                    c.getTelefono()
                });
            }
        }
        tabla.setModel(datosTabla);
    }

    public boolean insertar(Carrera c) {
        return carreraModel.insertar(c);
    }

    public boolean actualizar(Carrera c) {
        return carreraModel.actualizar(c);
    }

    public boolean eliminar(int id) {
        return carreraModel.eliminar(id);
    }
}