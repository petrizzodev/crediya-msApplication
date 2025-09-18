package co.com.crediya.r2dbc.mapper;

import co.com.crediya.model.loan_request.LoanRequest;
import co.com.crediya.model.loan_type.LoanType;
import co.com.crediya.model.status.Status;
import co.com.crediya.r2dbc.entity.LoanRequestEntity;
import co.com.crediya.r2dbc.entity.LoanTypeEntity;
import co.com.crediya.r2dbc.entity.StatusEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersistenceMapper {
    Status toDomain(StatusEntity entity);
    StatusEntity toEntity(Status domain);

    LoanType toDomain(LoanTypeEntity entity);
    LoanTypeEntity toEntity(LoanType domain);

    @Mapping(source = "statusId", target = "status.id")
    @Mapping(source = "loanTypeId", target = "loanType.id")
    LoanRequest toDomain(LoanRequestEntity entity);

    @Mapping(source = "status.id", target = "statusId")
    @Mapping(source = "loanType.id", target = "loanTypeId")
    LoanRequestEntity toEntity(LoanRequest domain);
}