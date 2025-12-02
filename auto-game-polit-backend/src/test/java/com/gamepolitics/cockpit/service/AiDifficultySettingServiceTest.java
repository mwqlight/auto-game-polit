package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiDifficultySettingCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiDifficultySettingResponse;
import com.gamepolitics.cockpit.entity.AiDifficultySetting;
import com.gamepolitics.cockpit.repository.AiDifficultySettingRepository;
import com.gamepolitics.cockpit.service.impl.AiDifficultySettingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class AiDifficultySettingServiceTest {

    @Mock
    private AiDifficultySettingRepository aiDifficultySettingRepository;

    @InjectMocks
    private AiDifficultySettingServiceImpl aiDifficultySettingService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateAiDifficultySetting() {
        // 准备测试数据
        AiDifficultySettingCreateRequest request = new AiDifficultySettingCreateRequest();
        request.setGameId("chess");
        request.setLevel(3);
        request.setName("Hard");
        request.setDescription("Hard difficulty level for chess");
        request.setThinkingTimeMs(5000);
        request.setErrorRate(5);
        request.setStrategyDepth(10);
        request.setResourceManagement(80);

        AiDifficultySetting aiDifficultySetting = new AiDifficultySetting();
        aiDifficultySetting.setId(1L);
        aiDifficultySetting.setDifficultyId(UUID.randomUUID().toString());
        aiDifficultySetting.setGameId(request.getGameId());
        aiDifficultySetting.setLevel(request.getLevel());
        aiDifficultySetting.setName(request.getName());
        aiDifficultySetting.setDescription(request.getDescription());
        aiDifficultySetting.setThinkingTimeMs(request.getThinkingTimeMs());
        aiDifficultySetting.setErrorRate(request.getErrorRate());
        aiDifficultySetting.setStrategyDepth(request.getStrategyDepth());
        aiDifficultySetting.setResourceManagement(request.getResourceManagement());

        // 设置mock行为
        when(aiDifficultySettingRepository.findByGameIdAndLevel(request.getGameId(), request.getLevel()))
                .thenReturn(Optional.empty());
        when(aiDifficultySettingRepository.save(any(AiDifficultySetting.class))).thenReturn(aiDifficultySetting);

        // 执行测试
        AiDifficultySettingResponse response = aiDifficultySettingService.createAiDifficultySetting(request);

        // 验证结果
        assertNotNull(response);
        assertEquals(request.getGameId(), response.getGameId());
        assertEquals(request.getLevel(), response.getLevel());
        assertEquals(request.getName(), response.getName());
        assertEquals(request.getDescription(), response.getDescription());
        assertEquals(request.getThinkingTimeMs(), response.getThinkingTimeMs());
        assertEquals(request.getErrorRate(), response.getErrorRate());
        assertEquals(request.getStrategyDepth(), response.getStrategyDepth());
        assertEquals(request.getResourceManagement(), response.getResourceManagement());
        
        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1))
                .findByGameIdAndLevel(request.getGameId(), request.getLevel());
        verify(aiDifficultySettingRepository, times(1)).save(any(AiDifficultySetting.class));
    }

    @Test
    public void testGetAiDifficultySettingById() {
        // 准备测试数据
        String difficultyId = UUID.randomUUID().toString();
        AiDifficultySetting aiDifficultySetting = new AiDifficultySetting();
        aiDifficultySetting.setId(1L);
        aiDifficultySetting.setDifficultyId(difficultyId);
        aiDifficultySetting.setGameId("sudoku");
        aiDifficultySetting.setLevel(2);
        aiDifficultySetting.setName("Medium");
        aiDifficultySetting.setDescription("Medium difficulty level for sudoku");
        aiDifficultySetting.setThinkingTimeMs(3000);
        aiDifficultySetting.setErrorRate(10);
        aiDifficultySetting.setStrategyDepth(5);
        aiDifficultySetting.setResourceManagement(50);

        // 设置mock行为
        when(aiDifficultySettingRepository.findByDifficultyId(difficultyId))
                .thenReturn(Optional.of(aiDifficultySetting));

        // 执行测试
        AiDifficultySettingResponse response = aiDifficultySettingService.getAiDifficultySettingById(difficultyId);

        // 验证结果
        assertNotNull(response);
        assertEquals(difficultyId, response.getDifficultyId());
        assertEquals("sudoku", response.getGameId());
        assertEquals(2, response.getLevel());
        assertEquals("Medium", response.getName());
        assertEquals(3000, response.getThinkingTimeMs());
        assertEquals(10, response.getErrorRate());
        assertEquals(5, response.getStrategyDepth());
        assertEquals(50, response.getResourceManagement());
        
        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1)).findByDifficultyId(difficultyId);
    }

    @Test
    public void testGetAiDifficultySettingByGameAndLevel() {
        // 准备测试数据
        String gameId = "snake";
        Integer level = 1;
        AiDifficultySetting aiDifficultySetting = new AiDifficultySetting();
        aiDifficultySetting.setId(1L);
        aiDifficultySetting.setDifficultyId(UUID.randomUUID().toString());
        aiDifficultySetting.setGameId(gameId);
        aiDifficultySetting.setLevel(level);
        aiDifficultySetting.setName("Easy");
        aiDifficultySetting.setDescription("Easy difficulty level for snake");
        aiDifficultySetting.setThinkingTimeMs(1000);
        aiDifficultySetting.setErrorRate(20);
        aiDifficultySetting.setStrategyDepth(3);
        aiDifficultySetting.setResourceManagement(30);

        // 设置mock行为
        when(aiDifficultySettingRepository.findByGameIdAndLevel(gameId, level))
                .thenReturn(Optional.of(aiDifficultySetting));

        // 执行测试
        AiDifficultySettingResponse response = aiDifficultySettingService.getAiDifficultySettingByGameAndLevel(gameId, level);

        // 验证结果
        assertNotNull(response);
        assertEquals(gameId, response.getGameId());
        assertEquals(level, response.getLevel());
        assertEquals("Easy", response.getName());
        assertEquals(1000, response.getThinkingTimeMs());
        assertEquals(20, response.getErrorRate());
        assertEquals(3, response.getStrategyDepth());
        assertEquals(30, response.getResourceManagement());
        
        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1)).findByGameIdAndLevel(gameId, level);
    }

    @Test
    public void testGetAiDifficultySettingsByGameId() {
        // 准备测试数据
        String gameId = "chess";
        AiDifficultySetting setting1 = new AiDifficultySetting();
        setting1.setId(1L);
        setting1.setDifficultyId(UUID.randomUUID().toString());
        setting1.setGameId(gameId);
        setting1.setLevel(1);
        setting1.setName("Easy");

        AiDifficultySetting setting2 = new AiDifficultySetting();
        setting2.setId(2L);
        setting2.setDifficultyId(UUID.randomUUID().toString());
        setting2.setGameId(gameId);
        setting2.setLevel(2);
        setting2.setName("Medium");

        List<AiDifficultySetting> settings = Arrays.asList(setting1, setting2);

        // 设置mock行为
        when(aiDifficultySettingRepository.findByGameId(gameId)).thenReturn(settings);

        // 执行测试
        List<AiDifficultySettingResponse> responses = aiDifficultySettingService.getAiDifficultySettingsByGameId(gameId);

        // 验证结果
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Easy", responses.get(0).getName());
        assertEquals("Medium", responses.get(1).getName());
        
        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1)).findByGameId(gameId);
    }

    @Test
    public void testGetAllAiDifficultySettings() {
        // 准备测试数据
        AiDifficultySetting setting1 = new AiDifficultySetting();
        setting1.setId(1L);
        setting1.setDifficultyId(UUID.randomUUID().toString());
        setting1.setGameId("chess");
        setting1.setLevel(1);
        setting1.setName("Easy");

        AiDifficultySetting setting2 = new AiDifficultySetting();
        setting2.setId(2L);
        setting2.setDifficultyId(UUID.randomUUID().toString());
        setting2.setGameId("sudoku");
        setting2.setLevel(2);
        setting2.setName("Medium");

        List<AiDifficultySetting> settings = Arrays.asList(setting1, setting2);

        // 设置mock行为
        when(aiDifficultySettingRepository.findAll()).thenReturn(settings);

        // 执行测试
        List<AiDifficultySettingResponse> responses = aiDifficultySettingService.getAllAiDifficultySettings();

        // 验证结果
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("chess", responses.get(0).getGameId());
        assertEquals("sudoku", responses.get(1).getGameId());
        
        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1)).findAll();
    }

    @Test
    public void testDeleteAiDifficultySetting() {
        // 准备测试数据
        String difficultyId = UUID.randomUUID().toString();
        AiDifficultySetting aiDifficultySetting = new AiDifficultySetting();
        aiDifficultySetting.setId(1L);
        aiDifficultySetting.setDifficultyId(difficultyId);

        // 设置mock行为
        when(aiDifficultySettingRepository.findByDifficultyId(difficultyId))
                .thenReturn(Optional.of(aiDifficultySetting));

        // 执行测试
        assertDoesNotThrow(() -> aiDifficultySettingService.deleteAiDifficultySetting(difficultyId));

        // 验证mock方法被调用
        verify(aiDifficultySettingRepository, times(1)).findByDifficultyId(difficultyId);
        verify(aiDifficultySettingRepository, times(1)).delete(aiDifficultySetting);
    }
}