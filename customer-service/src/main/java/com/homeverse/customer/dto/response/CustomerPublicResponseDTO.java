package com.homeverse.customer.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CustomerPublicResponseDTO {
    private Long id;
    private String publicId;
    private String fullName;
    private String avatarUrl;
    private String kycStatus;
    private String bannerUrl;

    private String phone;
    private LocalDateTime createdAt;
}