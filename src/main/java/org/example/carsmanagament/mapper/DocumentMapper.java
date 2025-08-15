package org.example.carsmanagament.mapper;

import org.example.carsmanagament.dtos.DocumentDto;
import org.example.carsmanagament.entity.Document;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

@Mapper
public interface DocumentMapper {

    DocumentMapper INSTANCE = Mappers.getMapper(DocumentMapper.class);

    DocumentDto toDocumentDto(Document document);

    Document toDocument(DocumentDto documentDto);

    List<DocumentDto> toDtoList(List<Document> documents);

    default Long map(UUID value) {
        return value != null ? value.getMostSignificantBits() : null;
    }

    default UUID map(Long value) {
        return value != null ? new UUID(value, 0) : null;
    }
}
