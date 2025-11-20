package datos.repository;

import datos.models.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {
    private final List<Estudiante> estudianteList = new ArrayList<>();

    public EstudianteRepository() {
    }

    public void addEstudiante(Estudiante estudiante) {
        estudianteList.add(estudiante);
    }

    public void updateEstudiante(Estudiante updatedEstudiante) {
        for (int i = 0; i < estudianteList.size(); i++) {
            if (estudianteList.get(i).getId().equals(updatedEstudiante.getId())) {
                estudianteList.set(i, updatedEstudiante);
                return;
            }
        }
    }

    public void deleteEstudiante(String deleteId) {
        estudianteList.removeIf(e -> e.getId().equals(deleteId));
    }

    public List<Estudiante> listEstudiantes() {
        return estudianteList;
    }
}