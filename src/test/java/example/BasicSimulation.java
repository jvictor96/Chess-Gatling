package example;

import io.gatling.javaapi.core.Assertion;
import static io.gatling.javaapi.core.CoreDsl.StringBody;
import static io.gatling.javaapi.core.CoreDsl.global;
import static io.gatling.javaapi.core.CoreDsl.jsonPath;
import static io.gatling.javaapi.core.CoreDsl.rampUsers;
import static io.gatling.javaapi.core.CoreDsl.scenario;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import static io.gatling.javaapi.http.HttpDsl.http;
import io.gatling.javaapi.http.HttpProtocolBuilder;

public class BasicSimulation extends Simulation {

  // Load VU count from system properties
  // Reference: https://docs.gatling.io/guides/passing-parameters/
  private static final int vu = Integer.getInteger("vu", 10);

  // Define HTTP configuration
  // Reference: https://docs.gatling.io/reference/script/protocols/http/protocol/
  private static final HttpProtocolBuilder httpProtocol = http.baseUrl("http://localhost:8080")
      .acceptHeader("application/json");
  // Define scenario
  // Reference: https://docs.gatling.io/reference/script/core/scenario/
  private static final ScenarioBuilder scenario = scenario("Scenario")
  .exec(
    http("Challenge")
    .post("/api/v1/player/Suzan/challenge/Michael")
    .body(StringBody("{\"movement\": \"e2e4\"}"))
    .asJson().check(jsonPath("$.id").saveAs("id"))
  ).pause(1).exec(
    http("Move1")
    .post("/api/v1/player/Michael/match/#{id}/move")
    .body(StringBody("{\"movement\": \"a7a6\"}")).asJson()
  ).pause(1).exec(
    http("Move2")
    .post("/api/v1/player/Suzan/match/#{id}/move")
    .body(StringBody("{\"movement\": \"f1c4\"}")).asJson()
  ).pause(1).exec(
    http("Move3")
    .post("/api/v1/player/Michael/match/#{id}/move")
    .body(StringBody("{\"movement\": \"a6a5\"}")).asJson()
  ).pause(1).exec(
    http("Move4")
    .post("/api/v1/player/Suzan/match/#{id}/move")
    .body(StringBody("{\"movement\": \"d1f3\"}")).asJson()
  ).pause(1).exec(
    http("Move5")
    .post("/api/v1/player/Michael/match/#{id}/move")
    .body(StringBody("{\"movement\": \"a5a4\"}")).asJson()
  ).pause(1).exec(
    http("Move6")
    .post("/api/v1/player/Suzan/match/#{id}/move")
    .body(StringBody("{\"movement\": \"f3f7\"}")).asJson()
  );

  // Define assertions
  // Reference: https://docs.gatling.io/reference/script/core/assertions/
  private static final Assertion assertion = global().failedRequests().count().lt(5L);

  // Define injection profile and execute the test
  // Reference: https://docs.gatling.io/reference/script/core/injection/
  {
    setUp(scenario.injectOpen(rampUsers(200).during(20))).assertions(assertion).protocols(httpProtocol);
  }
}
