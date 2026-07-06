package com.example.capcat;

public class Event {
    public enum EventType {//здесь прописаны все возможные и учитываемые события
        cup_missed, cup_catch, spawn_puddle, nothing
    }

    public EventType type;
    public cupObj cup;

    public Event(EventType type, cupObj cup){
        this.type=type;
        this.cup=cup;
    }
    public Event(EventType type){
        this.type=type;
    }
}
