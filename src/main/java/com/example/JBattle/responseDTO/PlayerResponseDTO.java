package com.example.JBattle.responseDTO;

public class PlayerResponseDTO {
    Long id;
    String name;
    String gameCode;
    int score;

    public PlayerResponseDTO() {
    }

    public PlayerResponseDTO(Long id, String name, String gameCode,int score) {
        this.id = id;
        this.name = name;
        this.gameCode = gameCode;
        this.score = score;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGameCode() {
        return gameCode;
    }

    public void setGameCode(String gameCode) {
        this.gameCode = gameCode;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
