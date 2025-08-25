package br.com.yutehub.loginservice.services;

public enum Topics {
    LOGIN_TOPIC("login-topic");

    private String topicName;

    private Topics(String topicName) {
        this.topicName  = topicName;
    }

    public String getTopicName() {
        return topicName;
    }
}
