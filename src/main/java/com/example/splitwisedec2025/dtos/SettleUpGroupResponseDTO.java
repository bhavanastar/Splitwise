package com.example.splitwisedec2025.dtos;

import com.example.splitwisedec2025.customObjects.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleUpGroupResponseDTO {
    private List<Transaction> transactionsDTOs;
    private ResponseStatus responseStatus;
}
