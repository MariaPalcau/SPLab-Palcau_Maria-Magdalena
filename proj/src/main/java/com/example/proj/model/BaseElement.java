package com.example.proj.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;

@Entity
@Table(name = "element")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Zone.class, name = "ZONE"),
        @JsonSubTypes.Type(value = Apartment.class, name = "APARTMENT"),
        @JsonSubTypes.Type(value = House.class, name = "HOUSE"),
        @JsonSubTypes.Type(value = Room.class, name = "ROOM"),
        @JsonSubTypes.Type(value = Note.class, name = "NOTE"),
        @JsonSubTypes.Type(value = ImageProxy.class, name = "IMAGE")
})
public abstract class BaseElement implements Element {
    @Id
    @GeneratedValue
    private long id;

    public long getId() {
        return id;
    }
}
