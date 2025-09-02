package dev.farhan.movies;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collation = "review")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Review  {
    @Id
    private Object Id;
    private String body;

    public Review(String body) {
        this.body = body;
    }
}
