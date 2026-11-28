package se.stockholmfootball.asteroids.api;
import se.stockholmfootball.asteroids.model.Score;import jakarta.transaction.Transactional;import jakarta.validation.Valid;import jakarta.ws.rs.*;import jakarta.ws.rs.core.*;import java.util.*;
@Path("/api/scores") @Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class ScoreResource {
 public record ScoreView(Long id,String name,int score,java.time.Instant createdAt){}
 @GET public List<ScoreView> list(){return Score.<Score>list("order by points desc, createdAt asc").stream().limit(10).map(s->new ScoreView(s.id,s.playerName,s.points,s.createdAt)).toList();}
 @GET @Path("/best") public ScoreView best(){Score s=Score.find("order by points desc, createdAt asc").firstResult();if(s==null)throw new NotFoundException();return new ScoreView(s.id,s.playerName,s.points,s.createdAt);}
 @POST @Transactional public Response create(@Valid ScoreRequest request){Score s=new Score();s.playerName=request.name().trim();s.points=request.score();s.persist();return Response.status(201).entity(new ScoreView(s.id,s.playerName,s.points,s.createdAt)).build();}
}
