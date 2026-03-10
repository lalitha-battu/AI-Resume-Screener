package com.example.resume.service;

import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResumeService {

    public Map<String, String> runPythonScript(String filePath) {

        Map<String, String> result = new HashMap<>();

        try {

            ProcessBuilder processBuilder = new ProcessBuilder(
                    "python",
                    "C:\\Users\\battu\\OneDrive\\Desktop\\AI-Resume-Screener\\AI\\resume_parser.py",
                    filePath
            );

            Process process = processBuilder.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            StringBuilder output = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            String pythonOutput = output.toString();

            // Split the output lines
            String[] lines = pythonOutput.split("\n");

            String score = lines[0].split(":")[1];
            String matched = lines[1].split(":")[1];
            String missing = lines[2].split(":")[1];

            result.put("score", score);
            result.put("matchedSkills", matched);
            result.put("missingSkills", missing);

        } catch (Exception e) {
            result.put("error", "Error running Python script");
        }

        return result;
    }
}

