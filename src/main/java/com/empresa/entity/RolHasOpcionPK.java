package com.empresa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class RolHasOpcionPK implements Serializable {

    @Column(name = "idrol")
    private Integer idRol;

    @Column(name = "idopcion")
    private Integer idOpcion;
}
