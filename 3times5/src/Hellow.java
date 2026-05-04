import java.util.Arrays;
import java.util.Random;
import java.awt.*; 
import java.awt.event.*; 
import java.util.ArrayList; 
import java.util.Random; 
import javax.swing.*;
import javax.swing.*; 
import java.awt.geom;


public class Hellow extends JPanel {
	public static int cell_value() {
		Random r = new Random();
		
		int r1 = r.nextInt(100);
		if(r1 < 11)
			return 1;
		else if(10 < r1 && r1 < 31)
			return 2;
		else if(30 < r1 && r1 < 51)
			return 3;
		else if(50 < r1 && r1 < 71)
			return 4;
		else if(70 < r1 && r1 < 101)
			return 5;
		
		return 0;
	  }
	
	public static boolean col_condition(int [][]x){
		for (int i = 0; i < x[1].length; i++) {
            if(x[0][i] == x[1][i] && x[1][i] == x[2][i]) {
            	return true;
            }
        }
		return false;
	}
	
	public static boolean row_condition(int [][]x){
		for (int i = 0; i < x.length; i++) {
            if(x[i][0] == x[i][1] && x[i][1] == x[i][2] && x[i][2] == x[i][3] && x[i][3] == x[i][4]) {
            	return true;
            }
        }
		return false;
	}
	public static boolean diag_down_condition(int [][]x){
		for (int i = 0; i < x[1].length-x.length; i++) {
            if(x[0][i] == x[1][i+1] && x[1][i+1] == x[2][i+2]) {
            	return true;
            }
        }
		return false;
	}
	
	public static boolean diag_upp_condition(int [][]x){
		for (int i = 0; i < x[1].length-x.length; i++) {
            if(x[2][i] == x[1][i+1] && x[1][i+1] == x[0][i+2]) {
            	return true;
            }
        }
		return false;
	}
	
	public static boolean V_condition(int [][]x){
        if(x[0][0] == x[1][1] && x[1][1] == x[2][2] && x[2][2] == x[1][3] && x[1][3] == x[0][4]) {
           return true;
        }
		return false;
	}
	
	public static boolean top_condition(int [][]x){
        if(x[2][0] == x[1][1] && x[1][1] == x[0][2] && x[0][2] == x[1][3] && x[1][3] == x[2][4]) {
           return true;
        }
		return false;
	}
	
	protected void cell_color(Graphics g,int index, int x, int y) {
		Graphics2D g2d = (Graphics2D) g;
		if(index == 1) {
			g2d.setColor(Color.RED);
		}
		else if (index == 2) {
			g2d.setColor(Color.BLUE);
		}
		else if (index == 3) {
			g2d.setColor(Color.GREEN);
		}
		else if (index == 4) {
			g2d.setColor(Color.YELLOW);
		}
		else {
			g2d.setColor(Color.BLACK);
		}
		g2d.fillOval(x, y, 50, 50); // x, y, width, height
	}
	
	protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Cleans the screen before redrawing
        for(int i = 0; i < 1000; i++) {
    		int [][] slot_result = {{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()},{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()},{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()}};
    		System.out.print(Arrays.deepToString(slot_result).replace("], ", "]\n"));
    		
    			System.out.println("");
    		
    			System.out.println("Row Result");
    			System.out.println(row_condition(slot_result));
    		
    			System.out.println("Col Result");
    			System.out.println(col_condition(slot_result));
    			
    			System.out.println("Diag_Down Result");
    			System.out.println(diag_down_condition(slot_result));
    			
    			System.out.println("Diag_UPP Result");
    			System.out.println(diag_upp_condition(slot_result));
    			
    			System.out.println("V Result");
    			System.out.println(V_condition(slot_result));
    			
    			System.out.println("top Result");
    			System.out.println(top_condition(slot_result));
    			
    			if(top_condition(slot_result)) {
    				System.out.println(i);
    				break;
    			}
    		}
           
        // Cast to Graphics2D for better control and smoother graphics
        Graphics2D g2d = (Graphics2D) g;
        
        // This makes the edges of your shapes smooth instead of pixelated
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
 
        
        System.out.println("top Result2222");
        int [][] slot_result = {{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()},{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()},{cell_value(),cell_value(),cell_value(),cell_value(),cell_value()}};
		System.out.println(col_condition(slot_result));
		System.out.print(Arrays.deepToString(slot_result).replace("], ", "]\n"));
		System.out.println(slot_result.length);
		
		for(int i = 0; i < slot_result.length; i++) {
			for(int j = 0; j < slot_result[0].length; j++) {
				cell_color(g,slot_result[i][j],50+75*j,50+75*i);
			}
		}
    }
	public static void main(String[] args) {
		
		// Create the window
        JFrame frame = new JFrame("My Java Masterpiece");
        Hellow panel = new Hellow();
        
        frame.add(panel); // Add our painting panel to the window
        frame.setSize(450, 350); // Set window size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Stop program when closed
        frame.setLocationRelativeTo(null); // Center the window on your screen
        frame.setVisible(true); // Make it appear!
		
     
	}

}

