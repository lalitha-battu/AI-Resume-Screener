package com.example.resume.util;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResumeParser {

    // 1️⃣ Extract text from resume (TXT file)
    public static String extractText(String filePath) throws Exception {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    // 2️⃣ Extract candidate name (example: first line of resume)
    public static String extractName(String content) {
        String[] lines = content.split("\n");
        return lines.length > 0 ? lines[0].trim() : "Unknown";
    }

    // 3️⃣ Extract email using regex
    public static String extractEmail(String content) {
        Pattern pattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]{2,}");
        Matcher matcher = pattern.matcher(content);
        return matcher.find() ? matcher.group() : "Not Found";
    }

    // 4️⃣ Extract skills (simple: convert all text to lowercase)
    public static String extractSkills(String content) {
        return content.toLowerCase();
    }

    // 5️⃣ Get matched skills from resume
    public static String getMatchedSkills(String resumeSkills, String requiredSkills) {
        List<String> matched = new ArrayList<>();
        for (String skill : requiredSkills.toLowerCase().split(",")) {
            if (resumeSkills.contains(skill.trim())) matched.add(skill.trim());
        }
        return String.join(", ", matched);
    }

    // 6️⃣ Get missing skills
    public static String getMissingSkills(String resumeSkills, String requiredSkills) {
        List<String> missing = new ArrayList<>();
        for (String skill : requiredSkills.toLowerCase().split(",")) {
            if (!resumeSkills.contains(skill.trim())) missing.add(skill.trim());
        }
        return String.join(", ", missing);
    }

    // 7️⃣ Calculate score (% of skills matched)
    public static int calculateScore(String resumeSkills, String requiredSkills) {
        String[] req = requiredSkills.toLowerCase().split(",");
        int total = req.length;
        int matched = getMatchedSkills(resumeSkills, requiredSkills).isEmpty() ? 0 :
                      getMatchedSkills(resumeSkills, requiredSkills).split(",").length;
        return (int)((matched * 100.0) / total);
    }
}