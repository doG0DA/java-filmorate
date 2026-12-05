package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Film.
 */
@Getter
@Setter
public class Film {

    private Long id;

    @NotBlank
    private String name;

    @Size(max = 200, message = "Максимальное описание описания - 200 символов!")
    private String description;

    private LocalDate releaseDate;

    @Positive
    private int duration;
}
