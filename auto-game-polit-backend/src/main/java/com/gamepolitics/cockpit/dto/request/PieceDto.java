package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class PieceDto {
    private String type;
    private String symbol;
    private String moves;
}