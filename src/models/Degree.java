package models;

public class Degree {
    public static final String[] NAMES = {"Matric", "Intermediate", "Bachelors", "Masters"};


    public static int getLevel(String degree) {
        for (int i = 0; i < NAMES.length; i++) {
            if (NAMES[i].equalsIgnoreCase(degree)) {
                return i + 1;
            }
        }
        return 1;
    }
}
