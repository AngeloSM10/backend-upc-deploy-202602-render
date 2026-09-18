package com.empresa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class UsuarioHasRolPK implements Serializable {

    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "idRol")
    private Integer idRol;
}
