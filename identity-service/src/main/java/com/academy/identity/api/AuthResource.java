package com.academy.identity.api;
import com.academy.common.dto.*;
import com.academy.common.security.Passwords;
import com.academy.identity.entity.User;
import io.smallrye.jwt.build.Jwt;
import io.smallrye.jwt.algorithm.SignatureAlgorithm;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Path("/")
@Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

  @ConfigProperty(name = "app.jwt.secret")
  String jwtSecret;

  @POST @Path("/auth/register") @Transactional
  public Response register(RegisterRequest req){
    if(User.find("email", req.email()).firstResultOptional().isPresent())
      throw new WebApplicationException("Email already exists", 409);
    var u = new User();
    u.email = req.email().trim().toLowerCase();
    u.name = req.name();
    u.role = (req.role()==null? "STUDENT": req.role());
    u.passwordHash = Passwords.hash(req.password());
    u.persist();
    return Response.status(201).entity(Map.of("id", u.id, "email", u.email)).build();
  }

  @POST @Path("/auth/login")
  public AuthResponse login(LoginRequest req){
    User u = User.find("email", req.email().trim().toLowerCase()).firstResult();
    if(u==null || !Passwords.verify(req.password(), u.passwordHash)) throw new WebApplicationException("Invalid credentials", 401);
    String token = Jwt.upn(u.email)
      .issuer("https://academy.local")
      .subject(u.id.toString())
      .groups(Set.of(u.role))
      .claim("name", u.name)
      .signWithSecret(jwtSecret); // ← firmamos con el secreto explícito
      //.sign();
    return new AuthResponse(token);
  }

  @GET @Path("/users/me") @RolesAllowed({"STUDENT","INSTRUCTOR","ADMIN"})
  public Map<String,Object> me(@jakarta.ws.rs.core.Context jakarta.ws.rs.core.SecurityContext ctx){
    var principal = ctx.getUserPrincipal();
    return Map.of("email", principal.getName());
  }
}
