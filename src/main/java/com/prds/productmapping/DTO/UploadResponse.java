package com.prds.productmapping.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UploadResponse {
    private int successCount;
    private int failedCount;
    private List<String> errors;
}
