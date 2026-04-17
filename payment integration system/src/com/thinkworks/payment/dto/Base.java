package com.thinkworks.payment.dto;

import java.time.LocalDateTime;

public abstract class Base {

    private String name;
    private LocalDateTime time;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public abstract void orderedAt();
    public abstract void orderedBy();

}
