package souradippatra.SpringBoot_BookStore_GraphQL.mapper;

import org.springframework.stereotype.Component;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.CategoryDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import java.util.stream.Collectors;

@Component
public class CategoryMapper {
    public CategoryDTO toDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setBookIds(category.getBooks().stream().map(b -> b.getId()).collect(Collectors.toList()));
        return dto;
    }
}
