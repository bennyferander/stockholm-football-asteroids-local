package se.stockholmfootball.asteroids.api;
import io.quarkus.test.junit.QuarkusTest;import org.junit.jupiter.api.*;import static io.restassured.RestAssured.given;import static org.hamcrest.Matchers.*;
@QuarkusTest @TestMethodOrder(MethodOrderer.OrderAnnotation.class) class ScoreResourceTest {
 @Test @Order(1) void returnsNotFoundWhenNoBestScore(){given().get("/api/scores/best").then().statusCode(404);}
 @Test @Order(2) void rejectsInvalidScoreOrName(){given().contentType("application/json").body("{\"name\":\"\",\"score\":-3}").post("/api/scores").then().statusCode(400);}
 @Test @Order(3) void savesListsAndOrdersScores(){given().contentType("application/json").body("{\"name\":\"ACE\",\"score\":1200}").post("/api/scores").then().statusCode(201).body("name",equalTo("ACE"));given().contentType("application/json").body("{\"name\":\"ROOKIE\",\"score\":100}").post("/api/scores").then().statusCode(201);given().get("/api/scores").then().statusCode(200).body("size()",greaterThanOrEqualTo(2)).body("[0].score",equalTo(1200));}
}
