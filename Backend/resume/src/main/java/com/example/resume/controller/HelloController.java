package com.example.resume.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.apache.tika.Tika;

import java.util.*;

@Controller
public class HelloController {

    @GetMapping("/")
    public String uploadPage() {
        return "upload";
    }

    @PostMapping("/resume/upload")
    public String handleUpload(@RequestParam("file") MultipartFile file, Model model) {

        try {

            Tika tika = new Tika();

            // Extract text from PDF or DOCX
            String content = tika.parseToString(file.getInputStream());

            content = content.toLowerCase();

            // Clean text
            content = content.replaceAll("[^a-zA-Z ]", " ");
            content = content.replaceAll("\\s+", " ");

            List<String> requiredSkills = Arrays.asList(
                    "java","spring","spring boot","mysql",
                    "html","css","javascript","docker","aws"
            );

            List<String> matched = new ArrayList<>();
            List<String> missing = new ArrayList<>();

            for(String skill : requiredSkills){

                if(content.contains(skill)){
                    matched.add(skill);
                } else {
                    missing.add(skill);
                }

            }

            int score = (matched.size()*100)/requiredSkills.size();

            model.addAttribute("score", score);
            model.addAttribute("matchedSkills", String.join(", ", matched));
            model.addAttribute("missingSkills", String.join(", ", missing));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "result";
    }
}