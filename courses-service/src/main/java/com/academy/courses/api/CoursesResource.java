package com.academy.courses.api;
import com.academy.common.dto.CreateCourseRequest;
import com.academy.courses.entity.Course;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.UUID;
import java.util.List;

@Path("/courses")
@Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class CoursesResource {
  @GET public List<Course> list(){ return Course.listAll(); }

  @GET @Path("/{id}") public Course get(@PathParam("id") UUID id){
    Course c = Course.findById(id); if(c==null) throw new NotFoundException(); return c;
  }

  @POST @RolesAllowed("INSTRUCTOR") @Transactional
  public Course create(CreateCourseRequest req, @jakarta.ws.rs.core.Context jakarta.ws.rs.core.SecurityContext ctx){
    var c = new Course();
    c.title = req.title(); c.price = req.price(); c.status = "DRAFT";
    c.instructorId = null; c.assetUrl = req.assetUrl();
    c.persist(); return c;
  }
}
