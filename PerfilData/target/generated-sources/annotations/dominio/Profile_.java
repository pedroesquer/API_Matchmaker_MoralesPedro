package dominio;

import java.util.Date;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-12-04T14:13:52", comments="EclipseLink-2.7.12.v20230209-rNA")
@StaticMetamodel(Profile.class)
public class Profile_ { 

    public static volatile SingularAttribute<Profile, String> apellidoPaterno;
    public static volatile SingularAttribute<Profile, Date> fechaNacimiento;
    public static volatile SingularAttribute<Profile, String> direccion;
    public static volatile SingularAttribute<Profile, String> nombre;
    public static volatile SingularAttribute<Profile, Integer> edad;
    public static volatile SingularAttribute<Profile, String> apellidoMaterno;
    public static volatile SingularAttribute<Profile, String> pais;
    public static volatile SingularAttribute<Profile, String> foto;
    public static volatile SingularAttribute<Profile, String> genero;
    public static volatile SingularAttribute<Profile, String> celular;
    public static volatile SingularAttribute<Profile, Integer> id;
    public static volatile SingularAttribute<Profile, String> telefono;
    public static volatile SingularAttribute<Profile, String> email;

}