package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentCounter = 1000;
    private static int courseCounter = 2000;

    public static String getNextStudentId() {
        return "S" + (++studentCounter);
    }

    public static String getNextCourseId() {
        return "C" + (++courseCounter);
    }

    public static String getStudentId() {
        return "";
    }
}
