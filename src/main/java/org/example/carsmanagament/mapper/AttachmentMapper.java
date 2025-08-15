package org.example.carsmanagament.mapper;

import org.example.carsmanagament.dtos.AttachmentDTO;
import org.example.carsmanagament.entity.Attachment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AttachmentMapper {

    AttachmentMapper INSTANCE = Mappers.getMapper(AttachmentMapper.class);

    AttachmentDTO toAttachmentDTO(Attachment attachment);

    Attachment toAttachment(AttachmentDTO attachmentDTO);
}
