/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

/**
 *
 * @author pedro
 */
public class MapperDTO {
    public static dtos.ProfileDTO toApiDTO(dominio.ProfileDTO dominioDTO) {
        if (dominioDTO == null) {
            return null;
        }

        dtos.ProfileDTO apiDTO = new dtos.ProfileDTO();

        apiDTO.setNombre(dominioDTO.getNombre());
        apiDTO.setApellidoPaterno(dominioDTO.getApellidoPaterno());
        apiDTO.setApellidoMaterno(dominioDTO.getApellidoMaterno());
        apiDTO.setFechaNacimiento(dominioDTO.getFechaNacimiento());
        apiDTO.setFoto(dominioDTO.getFoto());
        apiDTO.setEmail(dominioDTO.getEmail());
        apiDTO.setGenero(dominioDTO.getGenero());
        apiDTO.setPais(dominioDTO.getPais());
        apiDTO.setTelefono(dominioDTO.getTelefono());
        apiDTO.setCelular(dominioDTO.getCelular());
        apiDTO.setDireccion(dominioDTO.getDireccion());
        apiDTO.setEdad(dominioDTO.getEdad());

        return apiDTO;
    }
    
    
        public static ProfileDTO toDominioDTO(dtos.ProfileDTO apiDTO) {
        if (apiDTO == null) {
            return null;
        }

        ProfileDTO dominioDTO = new ProfileDTO();

        dominioDTO.setNombre(apiDTO.getNombre());
        dominioDTO.setApellidoPaterno(apiDTO.getApellidoPaterno());
        dominioDTO.setApellidoMaterno(apiDTO.getApellidoMaterno());
        dominioDTO.setFechaNacimiento(apiDTO.getFechaNacimiento());
        dominioDTO.setFoto(apiDTO.getFoto());
        dominioDTO.setEmail(apiDTO.getEmail());
        dominioDTO.setGenero(apiDTO.getGenero());
        dominioDTO.setPais(apiDTO.getPais());
        dominioDTO.setTelefono(apiDTO.getTelefono());
        dominioDTO.setCelular(apiDTO.getCelular());
        dominioDTO.setDireccion(apiDTO.getDireccion());
        dominioDTO.setEdad(apiDTO.getEdad());

        return dominioDTO;
    }
}
