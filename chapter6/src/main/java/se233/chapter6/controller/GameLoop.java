package se233.chapter6.controller;

import javafx.application.Platform;
import javafx.scene.input.KeyCode;
import se233.chapter6.model.Direction;
import se233.chapter6.model.Food;
import se233.chapter6.model.Snake;
import se233.chapter6.model.SpecialFood;
import se233.chapter6.view.GameStage;

public class GameLoop implements Runnable {
        private GameStage gameStage;
        private Snake snake;
        private Food food;
        private float interval = 1000.0f / 10;
        private boolean running;
        public int score = 0;
        public static boolean IS_TEST_MODE = false;

        private boolean isSpecialFoodActive;//+++++++++++++++++++++++++++++++++++++++++++++++++++++++


    private SpecialFood specialFood;
        public GameLoop(GameStage gameStage, Snake snake, Food food, SpecialFood specialFood) {
            this.snake = snake;
            this.gameStage = gameStage;
            this.food = food;
            this.specialFood = specialFood;
            this.isSpecialFoodActive = new java.util.Random().nextBoolean();//+++++++++++++++++++++++++++++++++++++++++++++++++++++++
            running = true;
        }
        private void keyProcess() {
            KeyCode curKey = gameStage.getKey();
            Direction curDirection = snake.getDirection();

            if (curKey == KeyCode.UP && curDirection != Direction.DOWN)
                snake.setDirection(Direction.UP);
            else if (curKey == KeyCode.DOWN && curDirection != Direction.UP)
                snake.setDirection(Direction.DOWN);
            else if (curKey == KeyCode.LEFT && curDirection != Direction.RIGHT)
                snake.setDirection(Direction.LEFT);
            else if (curKey == KeyCode.RIGHT && curDirection != Direction.LEFT)
                snake.setDirection(Direction.RIGHT);
            snake.move();
        }
    public void checkCollision() {
        if (isSpecialFoodActive) {
            if (snake.collided(specialFood)) {
                snake.grow();
                score += specialFood.getPoints();
                isSpecialFoodActive = new java.util.Random().nextBoolean();
                if (isSpecialFoodActive) {
                    specialFood.respawn();
                } else {
                    food.respawn();
                }
            }
        } else {
            if (snake.collided(food)) {
                snake.grow();
                score++;
                isSpecialFoodActive = new java.util.Random().nextBoolean();
                if (isSpecialFoodActive) {
                    specialFood.respawn();
                } else {
                    food.respawn();
                }
            }
        }

        if (snake.checkDead()) {
            running = false;
            if (!IS_TEST_MODE) {
                Platform.runLater(() -> gameStage.showGameOver(score));
            }
        }
    }

    //        public void checkCollision() {
//            if (snake.collided(food)) {
//                snake.grow();
//                food.respawn();
//                score++;
//            }
//            if (snake.collided(specialFood)) {
//                snake.grow();
//                specialFood.respawn();
//                score += specialFood.getPoints();
//            }
//            if (snake.checkDead()) {
//                running = false;
//                if (!IS_TEST_MODE) {
//                    Platform.runLater(() -> gameStage.showGameOver(score));
//                }
//
//            }
//        }
        private void redraw() {
            gameStage.render(snake, food, specialFood, isSpecialFoodActive);
//            gameStage.render(snake, food, specialFood);
        }
        @Override
        public void run() {
            while (running) {
                keyProcess();
                checkCollision();
                redraw();
                try {
                    Thread.sleep((long) interval);
                } catch (InterruptedException e) {
                    e.printStackTrace();

                }
            }
        }


    public int getScore() {return score;}

    public void setSpecialFoodActive(boolean value) {
        this.isSpecialFoodActive = value;
    }

}
