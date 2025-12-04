/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package persistencia;

import dominio.Profile;
import excepciones.PersistenciaException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author pedro
 */
public class ProfileDAOTest {
    
    public ProfileDAOTest() {
    }

    /**
     * Test of agregarPerfil method, of class ProfileDAO.
     */
    @Test
    public void testAgregarPerfil() throws Exception {
        Profile profile = new Profile();
        profile.setNombre("Pedro");
        profile.setApellidoPaterno("Morales");
        profile.setApellidoMaterno("Esquer");
        profile.setEmail("abc@email.coms");
        ProfileDAO profileDAO = new ProfileDAO();
        profileDAO.agregarPerfil(profile);
        
    }

    /**
     * Test of obtenterPerfilEdad method, of class ProfileDAO.
     */
    @Test
    public void testObtenterPerfilEdad() {
        ProfileDAO profileDAO = new ProfileDAO();
        try {
            List<Profile> perfil = profileDAO.buscarPorFiltros("", "", 30);
            for (Profile profile : perfil) {
                System.out.println(profile.getNombre());
            }
        } catch (PersistenciaException ex) {
            Logger.getLogger(ProfileDAOTest.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


    
}
