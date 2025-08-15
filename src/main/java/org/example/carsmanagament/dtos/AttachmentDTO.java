package org.example.carsmanagament.dtos;

import lombok.Data;

@Data
public class AttachmentDTO {
    private String s3Key;
    private String filename;
    private Long size;
    private String mime;
}
