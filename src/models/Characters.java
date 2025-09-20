package models;

import enums.KeyCharacter;

import java.util.List;
import java.util.Map;

public class Characters {
    private Long id;
    private Map<KeyCharacter, List<String>> characteristics;

    public Characters(Long id, Map<KeyCharacter, List<String>> characteristics) {
        this.id = id;
        this.characteristics = characteristics;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Map<KeyCharacter, List<String>> getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(Map<KeyCharacter, List<String>> characteristics) {
        this.characteristics = characteristics;
    }

    @Override
    public String toString() {
        return "Characters{" +
                "id=" + id +
                ", characteristics=" + characteristics +
                '}';
    }
}
