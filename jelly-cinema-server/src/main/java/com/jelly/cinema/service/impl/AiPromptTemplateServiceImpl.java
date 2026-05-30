package com.jelly.cinema.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jelly.cinema.mapper.AiPromptTemplateMapper;
import com.jelly.cinema.model.entity.AiPromptTemplate;
import com.jelly.cinema.service.AiPromptTemplateService;
import com.jelly.cinema.service.ai.AiPromptScene;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class AiPromptTemplateServiceImpl implements AiPromptTemplateService {

    private final AiPromptTemplateMapper aiPromptTemplateMapper;

    @Override
    public String getTemplate(AiPromptScene scene) {
        try {
            AiPromptTemplate template = aiPromptTemplateMapper.selectOne(new LambdaQueryWrapper<AiPromptTemplate>()
                    .eq(AiPromptTemplate::getSceneCode, scene.getCode())
                    .last("limit 1"));
            if (template != null && StringUtils.hasText(template.getTemplateContent())) {
                return template.getTemplateContent();
            }
        } catch (Exception ignored) {
        }
        return scene.getDefaultTemplate();
    }

    @Override
    public OpenAiChatOptions buildOptions(AiPromptScene scene) {
        Double temperature = scene.getDefaultTemperature();
        try {
            AiPromptTemplate template = aiPromptTemplateMapper.selectOne(new LambdaQueryWrapper<AiPromptTemplate>()
                    .eq(AiPromptTemplate::getSceneCode, scene.getCode())
                    .last("limit 1"));
            if (template != null && template.getTemperature() != null) {
                temperature = template.getTemperature().doubleValue();
            }
        } catch (Exception ignored) {
        }

        return OpenAiChatOptions.builder()
                .temperature(temperature)
                .maxTokens(scene.getDefaultMaxTokens())
                .build();
    }
}
