package ru.practicum.category.common;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;

@Builder
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryDto implements Serializable {
    static final long serialVersionUID = 1L;

    Long id;
    String name;
}