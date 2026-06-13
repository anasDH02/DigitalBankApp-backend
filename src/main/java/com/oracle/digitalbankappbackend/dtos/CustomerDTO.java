package com.oracle.digitalbankappbackend.dtos;

import lombok.Data;

/**
 * @author {ANAS DR}
 **/

@Data
public class CustomerDTO {
    private Long id;
    private String name;
    private String email;
}
