package myproject;

public class ControlStructures {
	 public static void main(String[] args) {
	        int num = 3;
	        if (num > 0) {
	            System.out.println("Positive");
	        } else {
	            System.out.println("Non-positive");
	        }

	        switch (num) {
	            case 1: System.out.println("One"); break;
	            case 2: System.out.println("Two"); break;
	            default: System.out.println("Other");
	        }

	        for (int i = 1; i <= 3; i++) {
	            System.out.println("i: " + i);
	        }

	        int j = 0;
	        while (j < 3) {
	            System.out.println("j: " + j);
	            j++;
	        }
	    }
	}


