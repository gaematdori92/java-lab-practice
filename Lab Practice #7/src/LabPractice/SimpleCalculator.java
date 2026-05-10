package LabPractice;

import java.util.Scanner;

class OutOfRangeException extends Exception {
}

class AddZeroException extends Exception {	
}

class SubtractZeroException extends Exception {
}

public class SimpleCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        try {
            char op = ' ';
            int index = -1;
            
            if (input.contains("+")) {
                op = '+';
                index = input.indexOf("+");
                } else if (input.contains("-")) {
                	op = '-';
                	index = input.indexOf("-");
                	}

            int a = Integer.parseInt(input.substring(0, index));
            int b = Integer.parseInt(input.substring(index + 1));

            if (op == '+') {
                if (a == 0 || b == 0) {
                    throw new AddZeroException();
                    }
                
                int result = a + b;

                if (a < 0 || a > 1000 || b < 0 || b > 1000 || result < 0 || result > 1000) {
                    throw new OutOfRangeException();
                    }

                System.out.println(result);
                } 
            
            else if (op == '-') {
            	if (a == 0 || b == 0) {
            		throw new SubtractZeroException();
            		}

                int result = a - b;

                if (a < 0 || a > 1000 || b < 0 || b > 1000 || result < 0 || result > 1000) {
                    throw new OutOfRangeException();
                    }

                System.out.println(result);
                }
            
        } catch (AddZeroException e) {
        	System.out.println("AddZeroException");
        	} catch (SubtractZeroException e) {
        		System.out.println("SubtractZeroException");
        		} catch (OutOfRangeException e) {
        			System.out.println("OutOfRangeException");
        			}
        
        sc.close();
        }
	}