package org.example.carsmanagament.mapper;

import org.example.carsmanagament.dtos.ServiceRecordDto;
import org.example.carsmanagament.entity.ServiceRecord;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ServiceRecordMapper {

    ServiceRecordMapper INSTANCE = Mappers.getMapper(ServiceRecordMapper.class);

    ServiceRecordDto toDto(ServiceRecord serviceRecord);

    ServiceRecord toEntity(ServiceRecordDto serviceRecordDto);
    
    List<ServiceRecordDto> toDtoList(List<ServiceRecord> serviceRecords);
}
