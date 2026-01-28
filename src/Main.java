import java.util.Scanner;

public class Main {
    public static void main (String[] args){
       System.out.print("Adressee's name: Anora" + "\nAddress: A.Sultonov 24 " + "\nPostal code: 170300" + "\nCountry: Uzbekistan");

        //problem 2
        Scanner input = new Scanner(System.in);
        System.out.print("\nYour name: ");
        String name = input.nextLine();
        System.out.println("Hello " + name + "!");

        /*problem 3
        double area = 4.5*7.9;
        double perimeter = 2*(4.5+7.9);
        System.out.println("Area: " + String.format("%.2f", area));
        System.out.println("Perimeter: " + String.format("%.2f", perimeter));

        //problem 4
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius and length of a cylinder: ");
        double radius = sc.nextDouble();
        double length = sc.nextDouble();
        double area = radius*radius*3.1415;
        double volume = area*length;
        System.out.print("\nThe area is " + String.format("%.4f", area1));
        System.out.print("\nThe volume is " + String.format("%.1f", volume));


        //problem 5
        Scanner pr = new Scanner(System.in);
        System.out.print("Enter mength of the sides and height of the equilateral triangle: ");
        double side = pr.nextDouble();
        double height = pr.nextDouble();
        double area = Math.sqrt(3)*side*side/4;
        double volume = area * height;
        System.out.print("\nThe area is " + String.format("%.2f", area));
        System.out.print("\nThe volume of the Triangular prism is " + String.format("%.2f", volume));


        //problem 6
        Scanner price = new Scanner(System.in);
        System.out.print("Enter the price of your meal; ");
        double price1 = price.nextDouble();
        double tip = price1 * 0.18;
        double tax = price1 * 0.12;
        double total = price1 + tip + tax;
        System.out.print("\nTip: " + String.format("%.2f", tip) + "\nTax: " + String.format("%.2f", tax) + "\nTotal price: " + String.format("%.2f", total));


        //problem 7
        Scanner num = new Scanner(System.in);
        System.out.print("Enter the driving distance: ");
        double distance = num.nextDouble();
        System.out.print("Enter miles per gallon: ");
        double gallon = num.nextDouble();
        System.out.print("Enter price per gallon: ");
        double price = num.nextDouble();
        double cost = distance / gallon * price;
        System.out.print("the cost of driving is $" + String.format("%.2f", cost));

        //problem 8
        Scanner dig = new Scanner(System.in);
        System.out.print("Enter four digit number: ");
        int d = dig.nextInt();
        int total = d/1000 + (d/100)%10 + (d/10)%100 + (d%10);
        System.out.print(d/1000 + "+" + (d/100)%10 + "+" + (d/10)%100 + "+" + d%1031 + "=" + total);


        //problem 9
        Scanner number = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int num1 =number.nextInt();
        int num2 = number.nextInt();
        int num3 = number.nextInt();
        int total = num1 + num2 + num3;
        int min = Math.min(num1, Math.min(num2, num3));
        int max = Math.max(num1, Math.max(num2, num3));
        int mid = total - max - min;
        System.out.print("Numbers in ascending order: "+ min + ", " + mid + ", " + max);

*/

    }
}
