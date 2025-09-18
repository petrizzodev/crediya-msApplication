package co.com.crediya.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table("solicitudes")
public class LoanRequestEntity {
    @Id
    private Long id;
    private BigDecimal amount;
    private Integer term;
    private String email;
    @Column("id_estado")
    private Integer statusId;
    @Column("id_tipo_prestamo")
    private Integer loanTypeId;
}