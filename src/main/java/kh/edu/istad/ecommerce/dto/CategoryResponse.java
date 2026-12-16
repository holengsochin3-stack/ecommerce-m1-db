package kh.edu.istad.ecommerce.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(Integer id, String name, String icon) {

}