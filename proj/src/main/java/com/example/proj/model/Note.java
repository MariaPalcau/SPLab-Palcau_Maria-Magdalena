package com.example.proj.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Note extends BaseElement {

    private String text;

    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    public Note(String text) {
        this.text = text;
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Note{" +
                "text='" + text + '\'' +
                '}';
    }
    @Override
    public void updateFrom(BaseElement other) {
        this.text = ((Note) other).text;
    }
}
