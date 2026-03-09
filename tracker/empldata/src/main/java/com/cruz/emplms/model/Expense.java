package com.cruz.emplms.model;

import lombok.Data;

@Data
public class Expense {

    private Long id;
    private String title;
    private Double amount;
    private String category;
    private String paymentMethod;
    private String date;
    private String notes;
    private String imagePath;

	// getters and setters
}
