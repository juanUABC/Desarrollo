
import my.avanti.desarrollo.dao.AlumnoDAO;
import my.avanti.desarrollo.persistence.HibernateUtil;
import mx.avanti.desarrollo.Alumno;

public class testDAO {

    public static void main(String[] args) {
        AlumnoDAO alumnoDAO = new AlumnoDAO(HibernateUtil.getEntityManager());



        for (Alumno alumno : alumnoDAO.findAll()) {
            System.out.println(alumno + "|| id [" + alumno.getId()+ "]");
        }
    }
}
