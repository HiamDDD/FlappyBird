package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {
    private int x,y;
    private int speed;
    private Texture texture;
    private int frameCounter;
    private int jumpHeight;
    private final int maxHeightOfJump = 200;
    private boolean jump;

    private Texture[] framesArray;
    private int width;
    private int height;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;

        return true;
    }

    public void setY(int ab){
        y = ab;
    }
    public  Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.texture = texture;
        this.speed = speed;
        this.width = width;
        this.height = height;
        framesArray = new Texture[] {
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png")
        };
    }
    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }
    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }
    public void draw (Batch batch){
        int frameMultiplier = 10;

        batch.draw (framesArray[frameCounter], x, y, width, height);

        frameCounter++;

        if (frameCounter == framesArray.length) {
            frameCounter = 0;
        }
    }
    public void dispose() {
        for (Texture frame : framesArray) {
            frame.dispose();
        }
    }
}
