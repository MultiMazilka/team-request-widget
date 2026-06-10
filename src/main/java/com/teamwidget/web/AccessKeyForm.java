package com.teamwidget.web;

import jakarta.validation.constraints.NotBlank;

public class AccessKeyForm {

    @NotBlank(message = "Введите ключ доступа тимлида.")
    private String accessKey;

    private String nextPath;

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getNextPath() {
        return nextPath;
    }

    public void setNextPath(String nextPath) {
        this.nextPath = nextPath;
    }
}

