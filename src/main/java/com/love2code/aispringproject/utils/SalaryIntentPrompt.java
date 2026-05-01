package com.love2code.aispringproject.utils;

import com.love2code.aispringproject.model.SalaryIntent;

public class SalaryIntentPrompt {

    public static String buildclassifyIntentPrompt(String userInput) {

        String prompt = """
                You are an intent classification system.
                 The user may ask in English or Hindi.
                           
                 Classify the question into ONE of the following intents:
                 - MAX_SALARY (highest salary)
                 - MIN_SALARY (lowest salary)
                 - AVERAGE_SALARY (average salary)
                 - UNKNOWN
                           
                 Respond with ONLY ONE word from the list above.
                 No explanation. No extra text.
                           
        User question:
        "%s"
        """.formatted(userInput);

        return prompt;
    }

    public static String buildEmployeeUiResponsePrompt(
            SalaryIntent intent,
            Object employeeData
    ) {
        return """
    You are an assistant responding to a user in an Employee Salary system.

    Context:
    - The intent has already been identified.
    - The data provided below is FINAL and CORRECT.
    - Do NOT change or calculate anything.
    - Only explain it clearly for the user.

    Intent:
    %s

    Data:
    %s

    Instructions:
    - Respond in simple, friendly language.
    - You may mix Hindi + English (Hinglish).
    - Keep the response short and clear.
    - Do NOT mention intent names.
    - Do NOT add assumptions.

    Generate the final response for the UI.
    """.formatted(intent.name(), employeeData);
    }

}
