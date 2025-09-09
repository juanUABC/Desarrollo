package mx.desarrollo.delegate;

import mx.avanti.desarrollo.Alumno;
import my.avanti.desarrollo.integration.ServiceLocator;

public class DelegateAlumno {
    public void saveAlumno(Alumno alumno){
        ServiceLocator.getInstanceAlumnoDAO().save(alumno);
    }

}