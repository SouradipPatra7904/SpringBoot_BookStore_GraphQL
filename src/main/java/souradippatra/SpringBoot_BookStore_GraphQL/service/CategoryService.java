package souradippatra.SpringBoot_BookStore_GraphQL.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.SpringBoot_BookStore_GraphQL.dto.CategoryDTO;
import souradippatra.SpringBoot_BookStore_GraphQL.exception.ResourceNotFoundException;
import souradippatra.SpringBoot_BookStore_GraphQL.mapper.CategoryMapper;
import souradippatra.SpringBoot_BookStore_GraphQL.model.Category;
import souradippatra.SpringBoot_BookStore_GraphQL.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
        return categoryMapper.toDTO(category);
    }

    public CategoryDTO createCategory(String name) {
        if (categoryRepository.existsByName(name)) {
            throw new IllegalArgumentException("Category already exists with name: " + name);
        }
        Category category = new Category();
        category.setName(name);
        return categoryMapper.toDTO(categoryRepository.save(category));
    }
}
