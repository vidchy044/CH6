package se233.chapter6.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import se233.chapter6.model.Food;
import se233.chapter6.model.Snake;
import se233.chapter6.model.SpecialFood;

public class GameStage extends Pane {
    public static final int WIDTH = 30;
    public static final int HEIGHT = 30;
    public static final int TILE_SIZE = 10;
    private Canvas canvas;
    private KeyCode key;
    private int snakeLength = 0;

    public GameStage(){
        this.setHeight(TILE_SIZE * HEIGHT);
        this.setWidth(TILE_SIZE * WIDTH);
        canvas = new Canvas(TILE_SIZE * WIDTH, TILE_SIZE * HEIGHT);
        this.getChildren().add(canvas);
    }
//    public void render(Snake snake, Food food){
//        this.snakeLength = snake.getLength();
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//        gc.clearRect(0,0,WIDTH*TILE_SIZE,HEIGHT*TILE_SIZE);
//        gc.setFill(Color.BLUE);
//        snake.getBody().forEach(p-> {
//            gc.fillRect(p.getX() * TILE_SIZE, p.getY() * TILE_SIZE, TILE_SIZE,
//                    TILE_SIZE);
//        });
//
//        gc.setFill(Color.RED);
//        gc.fillRect(food.getPosition().getX() * TILE_SIZE, food.getPosition().getY()
//                * TILE_SIZE, TILE_SIZE, TILE_SIZE);
//    }
public void render(Snake snake, Food food, SpecialFood specialFood, boolean isSpecialFoodActive) {
    this.snakeLength = snake.getLength();
    GraphicsContext gc = canvas.getGraphicsContext2D();
    gc.clearRect(0, 0, WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE);

    gc.setFill(Color.BLUE);
    snake.getBody().forEach(p -> {
        gc.fillRect(p.getX() * TILE_SIZE, p.getY() * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    });

    if (isSpecialFoodActive) {
        gc.setFill(Color.GREEN);
        gc.fillRect(specialFood.getPosition().getX() * TILE_SIZE, specialFood.getPosition().getY() * TILE_SIZE,
                TILE_SIZE, TILE_SIZE);
    } else {
        gc.setFill(Color.RED);
        gc.fillRect(food.getPosition().getX() * TILE_SIZE, food.getPosition().getY() * TILE_SIZE,
                TILE_SIZE, TILE_SIZE);
    }
}

//    public void render(Snake snake, Food food, SpecialFood specialFood) {
//        this.snakeLength = snake.getLength();
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//        gc.clearRect(0, 0, WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE);
//
//        gc.setFill(Color.BLUE);
//        snake.getBody().forEach(p -> {
//            gc.fillRect(p.getX() * TILE_SIZE, p.getY() * TILE_SIZE, TILE_SIZE, TILE_SIZE);
//        });
//
//        gc.setFill(Color.RED);
//        gc.fillRect(food.getPosition().getX() * TILE_SIZE, food.getPosition().getY() * TILE_SIZE,
//                TILE_SIZE, TILE_SIZE);
//
//        gc.setFill(Color.GREEN);
//        gc.fillRect(specialFood.getPosition().getX() * TILE_SIZE, specialFood.getPosition().getY() * TILE_SIZE,
//                TILE_SIZE, TILE_SIZE);
//    }

    public KeyCode getKey() { return key; }
    public void setKey(KeyCode key) { this.key = key; }

    public void showGameOver(int score) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText("Game Over!"+"\nThis is Your snake length : " + snakeLength()+"\nThis is Your score : " + score);

        alert.showAndWait();
    }
    private int snakeLength() {
        return this.snakeLength;
    }

}
