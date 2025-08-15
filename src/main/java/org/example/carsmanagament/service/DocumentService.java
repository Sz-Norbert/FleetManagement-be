package org.example.carsmanagament.service;

import lombok.RequiredArgsConstructor;
import org.example.carsmanagament.dtos.DocumentDto;
import org.example.carsmanagament.entity.Document;
import org.example.carsmanagament.mapper.DocumentMapper;
import org.example.carsmanagament.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentMapper documentMapper;

    @Transactional(readOnly = true)
    public List<DocumentDto> getAllDocuments(UUID orgId) {
        List<Document> documents = documentRepository.findByOrgIdOrderByCreatedAtDesc(orgId);
        return documentMapper.toDtoList(documents);
    }

    @Transactional(readOnly = true)
    public List<DocumentDto> getDocumentsByVehicle(UUID vehicleId) {
        List<Document> documents = documentRepository.findByVehicleIdOrderByCreatedAtDesc(vehicleId);
        return documentMapper.toDtoList(documents);
    }

    @Transactional(readOnly = true)
    public List<DocumentDto> getDocumentsByType(UUID orgId, String type) {
        List<Document> documents = documentRepository.findByOrgIdAndTypeOrderByCreatedAtDesc(orgId, type);
        return documentMapper.toDtoList(documents);
    }

    @Transactional(readOnly = true)
    public List<DocumentDto> getDocumentsByStatus(UUID orgId, String status) {
        List<Document> documents = documentRepository.findByOrgIdAndStatusOrderByCreatedAtDesc(orgId, status);
        return documentMapper.toDtoList(documents);
    }

    @Transactional(readOnly = true)
    public Optional<DocumentDto> getDocumentById(UUID documentId) {
        return documentRepository.findById(documentId)
                .map(documentMapper::toDocumentDto);
    }

    public DocumentDto createDocument(UUID orgId, UUID vehicleId, DocumentDto documentDto) {
        Document document = documentMapper.toDocument(documentDto);
        document.setOrgId(orgId);
        document.setVehicleId(vehicleId);
        
        Document savedDocument = documentRepository.save(document);
        return documentMapper.toDocumentDto(savedDocument);
    }

    public DocumentDto updateDocument(UUID documentId, DocumentDto documentDto) {
        Document existingDocument = documentRepository.findById(documentId)
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + documentId));
        
        existingDocument.setType(documentDto.getType());
        existingDocument.setIssueDate(documentDto.getIssueDate());
        existingDocument.setExpiryDate(documentDto.getExpiryDate());
        existingDocument.setStatus(documentDto.getStatus());
        existingDocument.setMeta(documentDto.getMeta());
        
        Document savedDocument = documentRepository.save(existingDocument);
        return documentMapper.toDocumentDto(savedDocument);
    }

    public void deleteDocument(UUID documentId) {
        if (!documentRepository.existsById(documentId)) {
            throw new IllegalArgumentException("Document not found with id: " + documentId);
        }
        documentRepository.deleteById(documentId);
    }

    @Transactional(readOnly = true)
    public List<DocumentDto> getExpiringDocuments(UUID orgId, int daysAhead) {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(daysAhead);
        
        List<Document> documents = documentRepository.findExpiringDocuments(orgId, startDate, endDate);
        return documentMapper.toDtoList(documents);
    }

    @Transactional(readOnly = true)
    public long getDocumentCount(UUID orgId) {
        return documentRepository.countByOrgId(orgId);
    }

    @Transactional(readOnly = true)
    public long getDocumentCountByStatus(UUID orgId, String status) {
        return documentRepository.countByOrgIdAndStatus(orgId, status);
    }
}