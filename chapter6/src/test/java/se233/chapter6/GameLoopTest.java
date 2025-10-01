package se233.chapter6;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se233.chapter6.controller.GameLoop;
import se233.chapter6.model.Direction;
import se233.chapter6.model.Food;
import se233.chapter6.model.Snake;
import se233.chapter6.model.SpecialFood;
import se233.chapter6.view.GameStage;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class GameLoopTest {
    private GameStage gameStage;
    private Snake snake;
    private Food food;
    private GameLoop gameLoop;
    private SpecialFood specialFood;
//    @BeforeAll
//    public static void initJfxRuntime() {
//        javafx.application.Platform.startup(() -> {
//        });
//    }
    @BeforeAll
    public static void initJfxRuntime() {
        // JavaFX can only be initialized once
        if (!Platform.isFxApplicationThread() && !Platform.isImplicitExit()) {
            Platform.startup(() -> {});
        }
    }
    @BeforeEach
    public void setUp() {
        gameStage = new GameStage();
        snake = new Snake(new Point2D(0, 0));
        food = new Food(new Point2D(0, 1));
        specialFood = new SpecialFood(new Point2D(0, 1));
        gameLoop = new GameLoop(gameStage, snake, food, specialFood);
        GameLoop.IS_TEST_MODE = true;
    }
    private void clockTickHelper() throws Exception {
        ReflectionHelper.invokeMethod(gameLoop, "keyProcess", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "checkCollision", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
    }
    @Test
    public void keyProcess_pressRight_snakeTurnRight() throws Exception {
        ReflectionHelper.setField(gameStage, "key", KeyCode.RIGHT);
        ReflectionHelper.setField(snake, "direction", Direction.DOWN);
        clockTickHelper();
        Direction currentDirection = (Direction) ReflectionHelper.getField(snake, "direction");
        assertEquals(Direction.RIGHT, currentDirection);
    }
    @Test
    public void collided_snakeEatFood_shouldGrow() throws Exception {
        clockTickHelper();
        assertTrue(snake.getLength() > 1);
        clockTickHelper();
        assertNotSame(food.getPosition(), new Point2D(0, 1));
    }

//    @Test
//    public void collided_snakeHitBorder_shouldDie() throws Exception {
//        ReflectionHelper.setField(gameStage, "key", KeyCode.LEFT);
//        clockTickHelper();
//        Boolean running = (Boolean) ReflectionHelper.getField(gameLoop, "running");
//        assertFalse(running);
//    }
@Test
public void collided_snakeHitBorder_shouldDie() throws Exception {
    snake = new Snake(new Point2D(0, 0));
    ReflectionHelper.setField(gameStage, "key", KeyCode.LEFT);
    gameLoop = new GameLoop(gameStage, snake, food, specialFood);

    clockTickHelper(); // snake.move() happens here
    Boolean running = (Boolean) ReflectionHelper.getField(gameLoop, "running");
    assertFalse(running);
}

//    @Test
//    public void redraw_calledThreeTimes_snakeAndFoodShouldRenderThreeTimes() throws Exception {
//        GameStage mockGameStage = Mockito.mock(GameStage.class);
//        Snake mockSnake = Mockito.mock(Snake.class);
//        Food mockFood = Mockito.mock(Food.class);
//        SpecialFood mockSpecialFood = Mockito.mock(SpecialFood.class);
//        GameLoop gameLoop = new GameLoop(mockGameStage, mockSnake, mockFood,  mockSpecialFood);
//        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
//        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
//        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
//        verify(mockGameStage, times(3)).render(mockSnake, mockFood, mockSpecialFood,true);
//    }
@Test
public void redraw_calledThreeTimes_snakeAndFoodShouldRenderThreeTimes() throws Exception {
    GameStage mockGameStage = Mockito.mock(GameStage.class);
    Snake mockSnake = Mockito.mock(Snake.class);
    Food mockFood = Mockito.mock(Food.class);
    SpecialFood mockSpecialFood = Mockito.mock(SpecialFood.class);

    GameLoop gameLoop = new GameLoop(mockGameStage, mockSnake, mockFood, mockSpecialFood);

    gameLoop.setSpecialFoodActive(true);

    ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
    ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
    ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);

    verify(mockGameStage, times(3)).render(mockSnake, mockFood, mockSpecialFood, true);
}

    //    @Test
//    public void testScoreIncreasesWhenSnakeEatsFood() {
//        int initialScore = gameLoop.getScore();
//        snake.setDirection(Direction.DOWN);
//        snake.move();
//        gameLoop.checkCollision();
//        assertEquals(initialScore + 1, gameLoop.getScore());
//    }
@Test
public void testScoreIncreasesWhenSnakeEatsFood() {
    snake = new Snake(new Point2D(0, 0));
    food = new Food(new Point2D(0, 1));
    specialFood = new SpecialFood(new Point2D(10, 10));
    gameLoop = new GameLoop(gameStage, snake, food, specialFood);
    gameLoop.setSpecialFoodActive(false);

    int initialScore = gameLoop.getScore();
    snake.setDirection(Direction.DOWN);
    snake.move();
    gameLoop.checkCollision();

    assertEquals(initialScore + 1, gameLoop.getScore());
}

    @Test
    public void testSpecialFoodIncreasesScore() throws Exception {
        snake = new Snake(new Point2D(0, 0));

        specialFood = new SpecialFood(new Point2D(0, 1));
        food = new Food(new Point2D(5, 5));
        gameLoop = new GameLoop(gameStage, snake, food, specialFood);
        gameLoop.setSpecialFoodActive(true);

        int initialScore = gameLoop.getScore();
        snake.setDirection(Direction.DOWN);
        snake.move();
        gameLoop.checkCollision();

        assertEquals(initialScore + 5, gameLoop.getScore());
    }

    @Test
    public void testSnakeCannotReverseDirection() throws Exception {
        gameStage = new GameStage();
        snake = new Snake(new Point2D(0, 0));
        food = new Food(new Point2D(5, 5));
        specialFood = new SpecialFood(new Point2D(10, 10));
        gameLoop = new GameLoop(gameStage, snake, food, specialFood);

        GameLoop.IS_TEST_MODE = true;
        snake.setDirection(Direction.RIGHT);

        ReflectionHelper.setField(gameStage, "key", KeyCode.LEFT);
        clockTickHelper();
        Direction currentDirectionAfterLeft = (Direction) ReflectionHelper.getField(snake, "direction");
        assertEquals(Direction.RIGHT, currentDirectionAfterLeft);

        ReflectionHelper.setField(gameStage, "key", KeyCode.DOWN);
        clockTickHelper();
        Direction currentDirectionAfterDown = (Direction) ReflectionHelper.getField(snake, "direction");
        assertEquals(Direction.DOWN, currentDirectionAfterDown);

        ReflectionHelper.setField(gameStage, "key", KeyCode.UP);
        clockTickHelper();
        Direction currentDirectionAfterUp = (Direction) ReflectionHelper.getField(snake, "direction");
        assertEquals(Direction.DOWN, currentDirectionAfterUp);
    }


}
