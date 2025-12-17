package com.example.JBattle.controller;

import com.example.JBattle.model.Game;
import com.example.JBattle.model.Question;
import com.example.JBattle.requestDTO.UserAnswerRequestDTO;
import com.example.JBattle.responseDTO.PlayerResponseDTO;
import com.example.JBattle.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/game")
@CrossOrigin("*")
public class GameController {

    @Autowired
    GameService gameService;

    @PostMapping("/create")
    public ResponseEntity createGame(){
        Game game = gameService.createGame();
        return new ResponseEntity<>(game.getGameCode(), HttpStatus.CREATED);
    }

    @PostMapping("/join/{gameCode}")
    public ResponseEntity joinGame(@RequestParam String playerName, @PathVariable String gameCode){
        try{
            PlayerResponseDTO player = gameService.joinGame(gameCode,playerName);
            return new ResponseEntity<>(player,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error joining this Game Room with this gameCode "+gameCode,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/players/{gameCode}")
    public ResponseEntity playersJoinedGame(@PathVariable String gameCode){
        try {
            List<PlayerResponseDTO> players = gameService.playersJoinedGame(gameCode);
            return new ResponseEntity<>(players,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error fetching players",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/startTime/{gameCode}")
    public ResponseEntity gameStartTime(@PathVariable String gameCode){
        try{
            Long startTime = gameService.gameStartTime(gameCode);
            return new ResponseEntity<>(startTime,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error fetching game start time",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/questions/{gameCode}")
    public ResponseEntity gameQuestions(@PathVariable String gameCode){
        try{
            List<Question> questionList = gameService.gameQuestions(gameCode);
            return new ResponseEntity<>(questionList,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error fetching questions for this particular game",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("submission")
    public ResponseEntity gameSubmission(@RequestBody UserAnswerRequestDTO userAnswers){
        try{
            gameService.calculateScore(userAnswers);
            return new ResponseEntity<>("Submitted successfully",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error processing user submission",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("leaderboard/{gameCode}")
    public ResponseEntity gameLeaderboard(@PathVariable String gameCode){
        try{
            List<PlayerResponseDTO> leaderboard = gameService.gameLeaderboard(gameCode);
            return new ResponseEntity<>(leaderboard,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Error fetching leaderboard from the server",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
