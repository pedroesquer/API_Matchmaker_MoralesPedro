package api;

import dtos.ProfileDTO;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;
import negocio.ProfileBO;
import persistencia.ProfileDAO;

/**
 * REST Web Service
 *
 * @author pedro
 */
@Path("perfiles")
@RequestScoped
public class PerfilesResource {

    @Context
    private UriInfo context;
    private final ProfileBO profileBO;
    private static final Logger logger = Logger.getLogger(PerfilesResource.class.getName());

    /**
     * Creates a new instance of PerfilesResource
     */
    public PerfilesResource() {
        this.profileBO = new ProfileBO(new ProfileDAO());
    }

    /**
     * Retrieves representation of an instance of api.PerfilesResource
     *
     * @return an instance of dtos.ProfileDTO
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getJson(@QueryParam("edad") Integer edad, @QueryParam("genero") String genero, @QueryParam("pais") String pais) {
        logger.info("GET perfiles -> genero=" + genero + ", pais=" + pais + ", edad=" + edad);
        try {
            dominio.ProfileDTO resultado = profileBO.buscarPerfil(genero, pais, edad);

            if (resultado == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("No se encontró perfil que coincida con los filtros.")
                        .build();
            }

            return Response.ok(resultado).build();

        } catch (Exception e) {
            logger.severe("Error en GET perfiles: " + e.getMessage());
            return Response.serverError()
                    .entity("Error interno al procesar la búsqueda.")
                    .build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addProfile(dominio.ProfileDTO content) {
        try {
            
            profileBO.agregarPerfil(content);  
            return Response.status(Response.Status.CREATED)
                    .entity("Perfil registrado correctamente.")
                    .build();

        } catch (Exception e) {
            logger.severe("Error en POST perfiles: " + e.getMessage());
            return Response.serverError()
                    .entity("Error al registrar el perfil.")
                    .build();
        }
    }

    /**
     * PUT method for updating or creating an instance of PerfilesResource
     *
     * @param content representation for the resource
     */
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void putJson(ProfileDTO content) {
    }
}
