/**
 * @description: Test class for Rectangle - create object, input values, print area & perimeter
 * @author: Truong Huu Tri
 * @version: 1.0
 * @created: 04-Sep-2025 10:06:00 PM
 */
package edu.iuh.fit.khdl;
import java.util.Scanner;

public class TestRectangle {
	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("Perimeter: " + rect.getPerimeter());
        System.out.println("Area: " + rect.getArea());
        System.out.println("Rectangle: " + rect.toString());

        sc.close();
    }
}
