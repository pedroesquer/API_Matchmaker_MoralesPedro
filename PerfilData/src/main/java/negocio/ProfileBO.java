/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import dominio.Profile;
import dominio.ProfileDTO;
import excepciones.NegocioException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import persistencia.IProfileDAO;

/**
 *
 * @author pedro
 */
public class ProfileBO {

    private final IProfileDAO profileDAO;

    public ProfileBO(IProfileDAO profileDAO) {
        this.profileDAO = profileDAO;
    }

    public void agregarPerfil(ProfileDTO dto) throws NegocioException {
        try {
            Profile entidad = ProfileMapper.fromDTO(dto);
            profileDAO.agregarPerfil(entidad);

        } catch (Exception e) {
            throw new NegocioException("Error al agregar perfil: " + e.getMessage(), e);
        }
    }

    public ProfileDTO buscarPerfil(String genero, String pais, Integer edad) throws NegocioException {
        try {
            List<Profile> perfiles = profileDAO.buscarPorFiltros(genero, pais, edad);

            if (perfiles == null || perfiles.isEmpty()) {
                return null;
            }

            Profile seleccionado;

            if (perfiles.size() == 1) {
                seleccionado = perfiles.get(0);

            } else {
                Random random = new Random();
                int index = random.nextInt(perfiles.size());
                seleccionado = perfiles.get(index);
            }

            return ProfileMapper.toDTO(seleccionado);

        } catch (Exception e) {
            throw new NegocioException("Error al buscar perfil: " + e.getMessage(), e);
        }
    }

}
