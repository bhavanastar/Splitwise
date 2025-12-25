package com.example.splitwisedec2025.controllers;

import com.example.splitwisedec2025.customObjects.Transaction;
import com.example.splitwisedec2025.dtos.*;
import com.example.splitwisedec2025.services.SettleUpService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SettleUpController {
    private SettleUpService settleUpService;

    public SettleUpController(SettleUpService settleUpService) {
        this.settleUpService = settleUpService;
    }

    private SettleUpUserResponseDTO settleUpUser(SettleUpUserRequestDTO settleUpUserRequestDTO) {
        SettleUpUserResponseDTO settleUpUserResponseDTO = new SettleUpUserResponseDTO();
        try {
            List<Transaction> transactions = settleUpService.settleUpUser(settleUpUserRequestDTO.getUserId());
            settleUpUserResponseDTO.setTransactionsDTOs(transactions);
            settleUpUserResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            settleUpUserResponseDTO.setResponseStatus(ResponseStatus.FAILURE);
        }
        return settleUpUserResponseDTO;
    }

    private SettleUpGroupResponseDTO settleUpGroup(SettleUpGroupRequestDTO settleUpGroupRequestDTO) {
        SettleUpGroupResponseDTO settleUpGroupResponseDTO = new SettleUpGroupResponseDTO();
        try {
            List<Transaction> transactions = settleUpService.settleUpGroup(settleUpGroupRequestDTO.getGroupId());
            settleUpGroupResponseDTO.setTransactionsDTOs(transactions);
            settleUpGroupResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            settleUpGroupResponseDTO.setResponseStatus(ResponseStatus.FAILURE);
        }
        return settleUpGroupResponseDTO;
    };
}
