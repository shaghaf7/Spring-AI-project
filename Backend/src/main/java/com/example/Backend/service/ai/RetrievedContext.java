package com.example.Backend.service.ai;

import java.util.List;

import com.example.Backend.dto.CitationDto;

public record RetrievedContext(
        List<CitationDto> citations,
        String contextText) {
}
