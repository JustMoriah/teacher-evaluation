package edu.utvt.hr.evaluation.teacher.common;

public enum Questions {
    Q1("On a scale from 0 to 10, how would you rate the clarity of the teacher's explanations?"),
    Q2("How well do you believe the teacher manages the classroom and maintains discipline?"),
    Q3("Do you feel that the teacher provides adequate support and guidance?"),
    Q4("Describe what a typical class with this teacher might look like."),
    Q5("Write any general comments or suggestions you have for the teacher.");

    private final String question;

    Questions(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }
}
