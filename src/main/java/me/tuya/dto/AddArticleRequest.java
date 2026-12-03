
package me.tuya.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import me.tuya.domain.Article;

@Getter
@Setter
@NoArgsConstructor
public class AddArticleRequest {

    private String title;
    private String content;

    public Article toEntity() {
        return Article.builder()
                .title(title)
                .content(content)
                .build();
    }
}
