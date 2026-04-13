package com.example.learningrace.responses;

public class QuestionResponse extends BasicResponse {

    private Long questionId;
    private String questionText;
    private String expiresAt;
    private String questionType;
    private String branchType;

    public QuestionResponse() {
    }

    public QuestionResponse(boolean success, String message, Long questionId, String questionText,
                            String expiresAt, String questionType, String branchType) {
        super(success, message);
        this.questionId = questionId;
        this.questionText = questionText;
        this.expiresAt = expiresAt;
        this.questionType = questionType;
        this.branchType = branchType;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public String getBranchType() {
        return branchType;
    }

    public void setBranchType(String branchType) {
        this.branchType = branchType;
    }
}