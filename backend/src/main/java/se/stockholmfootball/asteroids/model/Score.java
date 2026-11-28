package se.stockholmfootball.asteroids.model;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="high_score",indexes=@Index(name="idx_score_points",columnList="points DESC, created_at ASC"))
public class Score extends PanacheEntityBase {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(name="player_name",nullable=false,length=16) public String playerName;
 @Column(nullable=false) public int points;
 @Column(name="created_at",nullable=false,updatable=false) public Instant createdAt;
 @PrePersist void stamp(){if(createdAt==null)createdAt=Instant.now();}
}
