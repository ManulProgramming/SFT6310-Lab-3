package com.example.lab_3.Controller;

import com.example.lab_3.DTO.News.NewsCreateDto;
import com.example.lab_3.DTO.News.NewsResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.News;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/news")
public class NewsController {
    private final Map<Long, News> newss = new HashMap<>();
    private NewsResponseDto toDto(News news) {
        NewsResponseDto dto = new NewsResponseDto();
        dto.setId(news.getId());
        dto.setTitle(news.getTitle());
        dto.setContent(news.getContent());
        dto.setPublished(news.getPublished());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<NewsResponseDto>> getNewsByCompletion(@RequestParam(value="sent", required = false) Boolean published) {
        return ResponseEntity.ok(newss.values().stream()
                .filter(t -> published == null || Objects.equals(t.getPublished(),published))
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<NewsResponseDto> addNews(@Valid @RequestBody NewsCreateDto dto) {
        News news = new News();
        news.setId(IdGenerator.nextId());
        news.setTitle(dto.getTitle());
        news.setContent(dto.getContent());
        news.setPublished(dto.getPublished());
        newss.put(news.getId(), news);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(news));
    }
    @DeleteMapping
    public ResponseEntity<NewsResponseDto> deleteNewsById(@RequestParam long id) {
        News news = newss.get(id);
        if (news == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        newss.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(news));
    }
    @PutMapping
    public ResponseEntity<NewsResponseDto> updateNews(@RequestParam long id, @Valid @RequestBody NewsCreateDto dto){
        News news = newss.get(id);
        if (news == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        news.setTitle(dto.getTitle());
        news.setContent(dto.getContent());
        news.setPublished(dto.getPublished());
        return ResponseEntity.ok(toDto(news));
    }
}
