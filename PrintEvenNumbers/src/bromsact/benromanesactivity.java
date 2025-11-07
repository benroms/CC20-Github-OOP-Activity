package bromsact;

//program to print numbers from 1 to 10 and only even numbers
//coderr: Benedict Romanes

public class benromanesactivity {
	public static void main(String[] args) {
        System.out.println("Numbers from 1 to 10:");
        // Loop to print numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nEven numbers from 1 to 10:");
        // Loop to print only even numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}