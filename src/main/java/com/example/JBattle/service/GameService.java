package com.example.JBattle.service;

import com.example.JBattle.model.Game;
import com.example.JBattle.model.GameStatus;
import com.example.JBattle.model.Player;
import com.example.JBattle.model.Question;
import com.example.JBattle.repository.GameRepository;
import com.example.JBattle.repository.PlayerRepository;
import com.example.JBattle.repository.QuestionRepository;
import com.example.JBattle.requestDTO.AnswerRequestDTO;
import com.example.JBattle.requestDTO.UserAnswerRequestDTO;
import com.example.JBattle.responseDTO.PlayerResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public String gameCodeGenerate(){
        Random random = new Random();
        String gameCode = String.valueOf(100000 + random.nextInt(900000));

        return gameCode;
    }

    public Game createGame(){
        String gameCode = gameCodeGenerate();
        List<Question> questions = questionRepository.findRandomQuestions();

        Long startTime = System.currentTimeMillis() + (3*60*1000); //current time + 5 min in millis
        long endTime = System.currentTimeMillis() + (40*60*1000);

        Game game = new Game();
        game.setGameCode(gameCode);
        game.setGameStatus(GameStatus.WAITING);
        game.setQuestions(questions);
        game.setStartTime(startTime);
        game.setEndTime(endTime);

        gameRepository.save(game);
        return game;
    }

    public PlayerResponseDTO joinGame(String gameCode,String playerName){
        Optional<Game> optionalGame = Optional.of(gameRepository.findByGameCode(gameCode)
                .orElseThrow(() -> new RuntimeException("Invalid Game Code")));

        Game game = optionalGame.get();

        if(game.getGameStatus() != GameStatus.WAITING){
            throw new RuntimeException("Game Already Started");
        }

        Player player = new Player();
        player.setName(playerName);
        player.setGame(game);

        playerRepository.save(player);

        PlayerResponseDTO playerResponseDTO = new PlayerResponseDTO();
        playerResponseDTO.setId(player.getId());
        playerResponseDTO.setName(player.getName());
        playerResponseDTO.setGameCode(player.getGame().getGameCode());

        return playerResponseDTO;
    }

    public List<PlayerResponseDTO> playersJoinedGame(String gameCode) {
        Game game = gameRepository.findByGameCode(gameCode).orElseThrow(()-> new RuntimeException("game not found"));

        List<Player> players = game.getPlayers();
        List<PlayerResponseDTO> playersList = new ArrayList<>();

        for(Player p : players){
            PlayerResponseDTO pd = new PlayerResponseDTO();
            pd.setId(p.getId());
            pd.setName(p.getName());
            pd.setGameCode(p.getGame().getGameCode());

            playersList.add(pd);
        }
        return playersList;
    }

    public Long gameStartTime(String gameCode) {
        Game game = gameRepository.findByGameCode(gameCode).orElseThrow(()-> new RuntimeException("game not found"));

        return game.getStartTime();
    }

    public List<Question> gameQuestions(String gameCode) {
        Game game = gameRepository.findByGameCode(gameCode).orElseThrow(()-> new RuntimeException("game not found"));

        List<Question> questionList = game.getQuestions();
        return questionList;
    }

    public List<PlayerResponseDTO> gameLeaderboard(String gameCode) {
        Game game = gameRepository.findByGameCode(gameCode).orElseThrow(()-> new RuntimeException("game not found"));

        List<Player> players = game.getPlayers().
                stream().sorted((a,b) ->Integer.compare(b.getScore(),a.getScore()))
                .toList();

        List<PlayerResponseDTO> playerResponseDTOList = new ArrayList<>();
        for(Player player : players){
            PlayerResponseDTO p = new PlayerResponseDTO();
            p.setId(player.getId());
            p.setName(player.getName());
            p.setGameCode(player.getGame().getGameCode());
            p.setScore(player.getScore());

            playerResponseDTOList.add(p);
        }

        return playerResponseDTOList;
    }

    public Integer calculateScore(UserAnswerRequestDTO userAnswers){
        Player player = playerRepository.findById(Long.parseLong(userAnswers.getId()))
                .orElseThrow(()-> new RuntimeException("Player not found"));
        int score = 0;

        for(AnswerRequestDTO ans : userAnswers.getAnswerList()){
            Question question = questionRepository.findById(Long.parseLong(ans.getQuestionId()))
                    .orElseThrow(()-> new RuntimeException("Question not found"));

            if(question.getCorrectOption().equals(ans.getAnswer())){
                score++;
            }
        }
        player.setScore(score);
        playerRepository.save(player);
        return score;
    }
}
