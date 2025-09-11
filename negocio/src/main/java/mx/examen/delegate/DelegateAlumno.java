package mx.examen.delegate;

import mx.examen.entity.Alumno;
import mx.examen.integration.ServiceLocator;

public class DelegateAlumno {
    public void saveAlumno(Alumno alumno){
        ServiceLocator.getInstanceAlumnoDAO().save(alumno);
    }

}