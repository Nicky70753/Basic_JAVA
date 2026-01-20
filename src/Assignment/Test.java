package Assignment;

import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Robot;

public class Test {
	
	  public static void main(String[] args) throws Exception {
	        Robot robot = new Robot();
	        PointerInfo pointerInfo = MouseInfo.getPointerInfo();
	        Point startPos = pointerInfo.getLocation();

	        int startX = startPos.x;
	        int startY = startPos.y;

	        int targetX = startX + 50;
	        int targetY = startY + 30;

	        int steps = 50;

	        while (true) {
	            // Move from start to target
	            for (int i = 1; i <= steps; i++) {
	                int x = startX + (targetX - startX) * i / steps;
	                int y = startY + (targetY - startY) * i / steps;
	                robot.mouseMove(x, y);
	                // No delay here
	            }

	            // Move back from target to start
	            for (int i = 1; i <= steps; i++) {
	                int x = targetX + (startX - targetX) * i / steps;
	                int y = targetY + (startY - targetY) * i / steps;
	                robot.mouseMove(x, y);
	                // No delay here
	            }
	        }
	    }
	}
	

