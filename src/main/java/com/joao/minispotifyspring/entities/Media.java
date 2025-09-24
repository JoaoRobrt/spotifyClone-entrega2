package com.joao.minispotifyspring.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.joao.minispotifyspring.entities.enums.Genero;
import com.joao.minispotifyspring.entities.enums.MediaType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "media")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private MediaType type;

    @Enumerated(EnumType.STRING)
    private Genero genero;

    @NotNull(message = "A duração da mídia é obrigatória!")
    @Min(value = 1, message = "A duração deve ser no minimo 1 segundo!")
    @Column(nullable = false)
    private Integer durationInSeconds;

    @JsonIgnore
    @ManyToMany(mappedBy = "medias")
    private Set<PlayList> playLists = new LinkedHashSet<>();
}
