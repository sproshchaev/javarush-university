package com.javarush.quest.service;

import com.javarush.quest.model.QuestStep;

import java.util.HashMap;
import java.util.Map;

public class QuestService {
    private final Map<String, QuestStep> steps = new HashMap<>();

    public QuestService() {
        initStep();
    }

    private void initStep() {
        // Стартовый шаг
        steps.put("start", new QuestStep(
                "start", // id
                "Ты потерял память. Принять вызов НЛО?", // text
                "Принять вызов", // option1
                "Отклонить вызов", // option2
                "bridge", // nextStepId1
                "lose1"  // nextStepId2
        ));


        // Второй шаг
        steps.put("bridge", new QuestStep(
                "bridge", // id
                "Ты принял вызов. Поднимешься на мостик к капитану?", // text
                "Подняться на мостик", // option1
                "Отказаться", // option2
                "captain", // nextStepId1
                "lose2"  // nextStepId2
                ));

        // Третий шаг
        steps.put("captain", new QuestStep(
                "captain", // id
                "Ты поднялся на мостик. Ты кто?", // text
                "Рассказать правду о себе", // option1
                "Солгать о себе", // option2
                "win", // nextStepId1
                "lose3"  // nextStepId2
        ));

        // Победа!
        steps.put("win", new QuestStep(
                "win", // id
                "Победа!", // text
                null, // option1
                null, // option2
                null, // nextStepId1
                null  // nextStepId2
        ));

        // Поражение
        steps.put("lose1", new QuestStep(
                "lose1", // id
                "Поражение!", // text
                null, // option1
                null, // option2
                null, // nextStepId1
                null  // nextStepId2
        ));

        // Ты не пошел на переговоры
        steps.put("lose2", new QuestStep(
                "lose2", // id
                "Ты не пошел на переговоры!", // text
                null, // option1
                null, // option2
                null, // nextStepId1
                null  // nextStepId2
        ));

        // Твоя ложь разоблачена
        steps.put("lose3", new QuestStep(
                "lose3", // id
                "Твоя ложь разоблачена. Поражение!", // text
                null, // option1
                null, // option2
                null, // nextStepId1
                null  // nextStepId2
        ));

    }

    public QuestStep getStep(String id) {
        return steps.get(id);
    }

    public boolean isFinalStep(String stepId) {
        QuestStep step = steps.get(stepId);
        return step != null && step.getOption1() == null;
    }

}
