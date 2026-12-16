package com.training.training_backend.service;

import com.training.training_backend.domain.Visitor;
import com.training.training_backend.dto.CreateVisitorRequest;
import com.training.training_backend.dto.CreateVisitorResponse;
import com.training.training_backend.exception.VisitorNotFoundException;
import com.training.training_backend.repository.VisitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitorService {

    private final VisitorRepository visitorRepository;

    @Transactional()
    public CreateVisitorResponse createVisitor(CreateVisitorRequest request) {
        Visitor visitor = Visitor.create(
                request.firstName(), request.lastName(), request.dateOfBirth());
        Visitor savedVisitor = visitorRepository.save(visitor);

        return CreateVisitorResponse.from(savedVisitor);
    }

    @Transactional(readOnly = true)
    public CreateVisitorResponse getVisitor(String visitorNumber) {
        Visitor visitor = visitorRepository.findByVisitorNumber(visitorNumber)
                .orElseThrow(() -> new VisitorNotFoundException(visitorNumber));
        return CreateVisitorResponse.from(visitor);
    }

}
