package com.example.JBattle.requestDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UserAnswerRequestDTO {
    private String id;
    private String gameCode;
    private List<AnswerRequestDTO> answerList = new ArrayList<>();

    public UserAnswerRequestDTO() {
    }

    public UserAnswerRequestDTO(String id, String gameCode, List<AnswerRequestDTO> answerList) {
        this.id = id;
        this.gameCode = gameCode;
        this.answerList = answerList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGameCode() {
        return gameCode;
    }

    public void setGameCode(String gameCode) {
        this.gameCode = gameCode;
    }

    public List<AnswerRequestDTO> getAnswerList() {
        return answerList;
    }

    public void setAnswersList(List<AnswerRequestDTO> answerList) {
        this.answerList.addAll(answerList);
    }
}
