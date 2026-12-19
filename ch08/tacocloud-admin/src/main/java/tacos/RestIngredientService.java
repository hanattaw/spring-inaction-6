package tacos;

import java.util.List;
import org.springframework.web.client.RestClient;

public class RestIngredientService implements IngredientService {

  private static final String BASE_URL = "http://localhost:8080/api/ingredients";

  private final RestClient restClient;

  public RestIngredientService(String accessToken) {
    RestClient.Builder builder = RestClient.builder().baseUrl(BASE_URL);
    if (accessToken != null && !accessToken.isBlank()) {
      builder.defaultHeader("Authorization", "Bearer " + accessToken);
    }
    this.restClient = builder.build();
  }

  @Override
  public Iterable<Ingredient> findAll() {
    Ingredient[] ingredients = restClient.get()
        .retrieve()
        .body(Ingredient[].class);
    return ingredients == null ? List.of() : List.of(ingredients);
  }

  @Override
  public Ingredient addIngredient(Ingredient ingredient) {
    return restClient.post()
        .body(ingredient)
        .retrieve()
        .body(Ingredient.class);
  }
}