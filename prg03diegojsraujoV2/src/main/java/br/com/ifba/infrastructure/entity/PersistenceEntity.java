
package br.com.ifba.infrastructure.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class PersistenceEntity {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "entidade_seq"
    )
    @SequenceGenerator(
        name = "entidade_seq",
        sequenceName = "entidade_seq",
        allocationSize = 1
    )
    private Long codigo;

    public PersistenceEntity() {
    }

    public PersistenceEntity(Long codigo) {
        this.codigo = codigo;
    }
}
