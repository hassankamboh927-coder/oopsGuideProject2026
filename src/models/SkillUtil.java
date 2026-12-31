package models;

import java.util.ArrayList;
import java.util.List;

public class SkillUtil {

    //  here we convet  text into a list of skills so java does not treate the all skill as single String
    public static List<String> split(String text) {

        List<String> skills = new ArrayList<>();

        // Splits skills using comma or semicolon
        String[] parts = text.split("[,;]");

        // Checks each skill one by one
        for (int i = 0; i < parts.length; i++) {

            // remove  extra spaces
            String skill = parts[i].trim();

            // Adds skill if it is not empty or duplicate
            if (!skill.isEmpty() && !skills.contains(skill)) {
                skills.add(skill);
            }
        }

        return skills;
    }

    // Converts a list into text
    public static String join(List<String> skills, String separator) {

        String result = "";

        for (int i = 0; i < skills.size(); i++) {

            // Adds the current skill
            result += skills.get(i);

            // Adds separator between skills
            if (i < skills.size() - 1) {
                result += separator;
            }
        }

        return result;
    }
}