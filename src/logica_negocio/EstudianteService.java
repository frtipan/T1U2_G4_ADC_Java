package logica_negocio;

import datos.models.Estudiante;
import datos.repository.EstudianteRepository;
import java.util.List;
import java.util.regex.Pattern;

public class EstudianteService {
    private final EstudianteRepository repo = new EstudianteRepository();

    private final Pattern validNameRegex = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");

    public void add(String name, String age) throws Exception {
        validarNombre(name);
        int validAge = validarEdad(age);

        // Simulamos el ID único usando nanoTime
        String id = String.valueOf(System.nanoTime());
        repo.addEstudiante(new Estudiante(id, name, validAge));
    }

    public void modify(String id, String name, String age) throws Exception {
        validarNombre(name);
        int validAge = validarEdad(age);

        repo.updateEstudiante(new Estudiante(id, name, validAge));
    }

    public List<Estudiante> list() {
        return repo.listEstudiantes();
    }

    public void delete(String id) {
        repo.deleteEstudiante(id);
    }

    private void validarNombre(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("El nombre no puede estar vacío");
        }
        if (!validNameRegex.matcher(name).matches()) {
            throw new Exception("El nombre solo puede contener letras");
        }
    }

    private int validarEdad(String age) throws Exception {
        int estAge;
        try {
            estAge = Integer.parseInt(age);
        } catch (NumberFormatException e) {
            throw new Exception("La edad debe ser un número válido");
        }

        if (estAge < 0 || estAge > 100) {
            throw new Exception("La edad debe estar entre 0 y 100 años");
        }

        return estAge;
    }
}