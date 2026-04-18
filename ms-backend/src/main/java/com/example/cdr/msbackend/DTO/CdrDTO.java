package com.example.cdr.msbackend.DTO;

import lombok.Getter;
import lombok.Setter;

public record CdrDTO (
        String source,
        String destination,
        String startTime,
        String service,
        Double usageAmount
){}
