
import mx.examen.dao.AlumnoDAO;
import mx.examen.persistence.HibernateUtil;
import mx.examen.entity.Alumno;

import java.util.List;

public class testDAO {

    public static void main(String[] args) {
        AlumnoDAO alumnoDAO = new AlumnoDAO(HibernateUtil.getEntityManager());


        System.out.println("Helloooo");
        for (Alumno alumno : alumnoDAO.findAll()) {
            System.out.println(alumno + "|| id [" + alumno.getId()+ "]");
        }
    }
}
