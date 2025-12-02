package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.XiangqiGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.XiangqiGameResponse;

import java.util.List;

public interface XiangqiGameService {
    XiangqiGameResponse createXiangqiGame(XiangqiGameCreateRequest request);
    XiangqiGameResponse getXiangqiGameById(String gameId);
    XiangqiGameResponse makeMove(String gameId, String moveNotation);
    XiangqiGameResponse resignGame(String gameId, String playerId);
    List<XiangqiGameResponse> getAllXiangqiGames();
    void deleteXiangqiGame(String gameId);
}