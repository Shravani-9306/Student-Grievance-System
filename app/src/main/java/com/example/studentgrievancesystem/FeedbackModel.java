package com.example.studentgrievancesystem;

public class FeedbackModel {
    private String name, email, feedback, emojiRating;
    private boolean anonymous;

    public FeedbackModel() {

    }

    public FeedbackModel(String name, String email, String feedback, String emojiRating, boolean anonymous) {
        this.name = name;
        this.email = email;
        this.feedback = feedback;
        this.emojiRating = emojiRating;
        this.anonymous = anonymous;
    }


    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getFeedback() { return feedback; }
    public String getEmojiRating() { return emojiRating; }
    public boolean isAnonymous() { return anonymous; }
}
