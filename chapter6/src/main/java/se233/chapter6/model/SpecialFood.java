package se233.chapter6.model;

import javafx.geometry.Point2D;
import se233.chapter6.view.GameStage;

public class SpecialFood extends Food {
    public static final int SPECIAL_FOOD_POINTS = 5;
    public SpecialFood() {
        super(new Point2D(
                new java.util.Random().nextInt(GameStage.WIDTH),
                new java.util.Random().nextInt(GameStage.HEIGHT)
        ));
    }
    public SpecialFood(Point2D position) {
        super(position);
    }
    @Override
    public void respawn() {
        Point2D prev_position = this.getPosition();
        do {
            this.position = new Point2D(rn.nextInt(GameStage.WIDTH), rn.nextInt(GameStage.HEIGHT));
        } while (prev_position.equals(this.position));
    }
    public int getPoints() {
        return SPECIAL_FOOD_POINTS;
    }
}
