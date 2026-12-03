
package me.tuya.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import me.tuya.domain.Article;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class ArticleResponse {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;

    public ArticleResponse(Article entity) {
        this.id = entity.getId();
        this.title = entity.getTitle();
        this.content = entity.getContent();
        this.createdAt = entity.getCreatedAt();
    }
}
