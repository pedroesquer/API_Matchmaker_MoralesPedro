/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import dominio.Profile;
import excepciones.PersistenciaException;
import java.util.List;

/**
 *
 * @author pedro
 */
public interface IProfileDAO {

    public void agregarPerfil(Profile perfil) throws PersistenciaException;
    public List<Profile> buscarPorFiltros(String genero, String pais, Integer edad) throws PersistenciaException;


}
