package se.stockholmfootball.asteroids.api;
import jakarta.validation.constraints.*;
public record ScoreRequest(@NotBlank @Size(max=16) @Pattern(regexp="[\\p{L}\\p{N} _-]+") String name,@Min(0) @Max(100000000) int score) {}
