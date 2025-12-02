package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiPersonalityCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiPersonalityResponse;
import com.gamepolitics.cockpit.entity.AiPersonality;
import com.gamepolitics.cockpit.repository.AiPersonalityRepository;
import com.gamepolitics.cockpit.service.impl.AiPersonalityServiceImpl;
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

public class AiPersonalityServiceTest {

    @Mock
    private AiPersonalityRepository aiPersonalityRepository;

    @InjectMocks
    private AiPersonalityServiceImpl aiPersonalityService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateAiPersonality() {
        // 准备测试数据
        AiPersonalityCreateRequest request = new AiPersonalityCreateRequest();
        request.setName("Aggressive Player");
        request.setDescription("An aggressive AI personality");
        request.setAggressiveness(90);
        request.setDefensiveness(30);
        request.setRiskTaking(80);
        request.setPlanning(60);
        request.setReactionSpeed(85);

        AiPersonality aiPersonality = new AiPersonality();
        aiPersonality.setId(1L);
        aiPersonality.setPersonalityId(UUID.randomUUID().toString());
        aiPersonality.setName(request.getName());
        aiPersonality.setDescription(request.getDescription());
        aiPersonality.setAggressiveness(request.getAggressiveness());
        aiPersonality.setDefensiveness(request.getDefensiveness());
        aiPersonality.setRiskTaking(request.getRiskTaking());
        aiPersonality.setPlanning(request.getPlanning());
        aiPersonality.setReactionSpeed(request.getReactionSpeed());

        // 设置mock行为
        when(aiPersonalityRepository.save(any(AiPersonality.class))).thenReturn(aiPersonality);

        // 执行测试
        AiPersonalityResponse response = aiPersonalityService.createAiPersonality(request);

        // 验证结果
        assertNotNull(response);
        assertEquals(request.getName(), response.getName());
        assertEquals(request.getDescription(), response.getDescription());
        assertEquals(request.getAggressiveness(), response.getAggressiveness());
        assertEquals(request.getDefensiveness(), response.getDefensiveness());
        assertEquals(request.getRiskTaking(), response.getRiskTaking());
        assertEquals(request.getPlanning(), response.getPlanning());
        assertEquals(request.getReactionSpeed(), response.getReactionSpeed());
        
        // 验证mock方法被调用
        verify(aiPersonalityRepository, times(1)).save(any(AiPersonality.class));
    }

    @Test
    public void testGetAiPersonalityById() {
        // 准备测试数据
        String personalityId = UUID.randomUUID().toString();
        AiPersonality aiPersonality = new AiPersonality();
        aiPersonality.setId(1L);
        aiPersonality.setPersonalityId(personalityId);
        aiPersonality.setName("Defensive Player");
        aiPersonality.setDescription("A defensive AI personality");
        aiPersonality.setAggressiveness(20);
        aiPersonality.setDefensiveness(90);
        aiPersonality.setRiskTaking(30);
        aiPersonality.setPlanning(70);
        aiPersonality.setReactionSpeed(60);

        // 设置mock行为
        when(aiPersonalityRepository.findByPersonalityId(personalityId)).thenReturn(Optional.of(aiPersonality));

        // 执行测试
        AiPersonalityResponse response = aiPersonalityService.getAiPersonalityById(personalityId);

        // 验证结果
        assertNotNull(response);
        assertEquals(personalityId, response.getPersonalityId());
        assertEquals("Defensive Player", response.getName());
        assertEquals(20, response.getAggressiveness());
        assertEquals(90, response.getDefensiveness());
        assertEquals(30, response.getRiskTaking());
        assertEquals(70, response.getPlanning());
        assertEquals(60, response.getReactionSpeed());
        
        // 验证mock方法被调用
        verify(aiPersonalityRepository, times(1)).findByPersonalityId(personalityId);
    }

    @Test
    public void testGetAllAiPersonalities() {
        // 准备测试数据
        AiPersonality personality1 = new AiPersonality();
        personality1.setId(1L);
        personality1.setPersonalityId(UUID.randomUUID().toString());
        personality1.setName("Balanced Player");
        personality1.setAggressiveness(50);
        personality1.setDefensiveness(50);
        personality1.setRiskTaking(50);
        personality1.setPlanning(50);
        personality1.setReactionSpeed(50);

        AiPersonality personality2 = new AiPersonality();
        personality2.setId(2L);
        personality2.setPersonalityId(UUID.randomUUID().toString());
        personality2.setName("Cautious Player");
        personality2.setAggressiveness(20);
        personality2.setDefensiveness(80);
        personality2.setRiskTaking(20);
        personality2.setPlanning(80);
        personality2.setReactionSpeed(40);

        List<AiPersonality> personalities = Arrays.asList(personality1, personality2);

        // 设置mock行为
        when(aiPersonalityRepository.findAll()).thenReturn(personalities);

        // 执行测试
        List<AiPersonalityResponse> responses = aiPersonalityService.getAllAiPersonalities();

        // 验证结果
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Balanced Player", responses.get(0).getName());
        assertEquals("Cautious Player", responses.get(1).getName());
        
        // 验证mock方法被调用
        verify(aiPersonalityRepository, times(1)).findAll();
    }

    @Test
    public void testDeleteAiPersonality() {
        // 准备测试数据
        String personalityId = UUID.randomUUID().toString();
        AiPersonality aiPersonality = new AiPersonality();
        aiPersonality.setId(1L);
        aiPersonality.setPersonalityId(personalityId);

        // 设置mock行为
        when(aiPersonalityRepository.findByPersonalityId(personalityId)).thenReturn(Optional.of(aiPersonality));

        // 执行测试
        assertDoesNotThrow(() -> aiPersonalityService.deleteAiPersonality(personalityId));

        // 验证mock方法被调用
        verify(aiPersonalityRepository, times(1)).findByPersonalityId(personalityId);
        verify(aiPersonalityRepository, times(1)).delete(aiPersonality);
    }
}