/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import dominio.Profile;
import dominio.ProfileDTO;

/**
 *
 * @author pedro
 */
public class ProfileMapper {

    public static ProfileDTO toDTO(Profile entity) {
        if (entity == null) {
            return null;
        }

        ProfileDTO dto = new ProfileDTO();

        dto.setNombre(entity.getNombre());
        dto.setApellidoPaterno(entity.getApellidoPaterno());
        dto.setApellidoMaterno(entity.getApellidoMaterno());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setFoto(entity.getFoto());
        dto.setEmail(entity.getEmail());
        dto.setGenero(entity.getGenero());
        dto.setPais(entity.getPais());
        dto.setTelefono(entity.getTelefono());
        dto.setCelular(entity.getCelular());
        dto.setDireccion(entity.getDireccion());
        dto.setEdad(entity.getEdad());

        return dto;
    }

    public static Profile fromDTO(ProfileDTO dto) {
        if (dto == null) {
            return null;
        }

        Profile entity = new Profile();

        entity.setNombre(dto.getNombre());
        entity.setApellidoPaterno(dto.getApellidoPaterno());
        entity.setApellidoMaterno(dto.getApellidoMaterno());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setFoto(dto.getFoto());
        entity.setEmail(dto.getEmail());
        entity.setGenero(dto.getGenero());
        entity.setPais(dto.getPais());
        entity.setTelefono(dto.getTelefono());
        entity.setCelular(dto.getCelular());
        entity.setDireccion(dto.getDireccion());
        entity.setEdad(dto.getEdad());

        return entity;
    }

}
