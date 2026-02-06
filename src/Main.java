import java.util.*;

void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Choose problem (1–12):");
    int choice = sc.nextInt();

    switch (choice) {
        case 1 -> problem1();
        case 2 -> problem2();
        case 3 -> problem3();
        case 4 -> problem4();
        case 5 -> problem5();
        case 6 -> problem6();
        case 7 -> problem7();
        case 8 -> problem8();
        case 9 -> problem9();
        case 10 -> problem10();
        case 11 -> problem11();
        case 12 -> problem12();
        default -> System.out.println("Invalid choice");
    }
}


void problem1() {
    Scanner sc = new Scanner(System.in);
    int sum = 0;
    while (sc.hasNextInt()) {
        sum += sc.nextInt();
    }
    System.out.println(sum);
}

void problem2() {
    Random r = new Random();
    int radius = r.nextInt(10) + 1;

    double c = 2 * Math.PI * radius;
    double a = Math.PI * radius * radius;

    System.out.printf("Circumference: %.2f%n", c);
    System.out.printf("Area: %.2f%n", a);
}

void problem3() {
    Scanner sc = new Scanner(System.in);
    int score = sc.nextInt();

    if (score < 0 || score > 100)
        System.out.println("Invalid score");
    else if (score >= 90)
        System.out.println("Grade: A");
    else if (score >= 80)
        System.out.println("Grade: B");
    else if (score >= 70)
        System.out.println("Grade: C");
    else if (score >= 60)
        System.out.println("Grade: D");
    else
        System.out.println("Grade: F");
}

void problem4() {
    Scanner sc = new Scanner(System.in);
    double w = sc.nextDouble();
    double h = sc.nextDouble();

    double bmi = w / (h * h);
    System.out.printf("BMI: %.2f%n", bmi);

    if (bmi < 18.5)
        System.out.println("Underweight");
    else if (bmi < 25)
        System.out.println("Normal weight");
    else if (bmi < 30)
        System.out.println("Overweight");
    else
        System.out.println("Obese");
}

void problem5() {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int sum = 0;

    for (int i = 1; i <= n; i++)
        sum += i * i;
    System.out.println("Sum = " + sum);
}

void problem6() {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long fact = 1;

    for (int i = 1; i <= n; i++)
        fact *= i;
    System.out.println("Factorial: " + fact);
}

void problem7() {
    Scanner sc = new Scanner(System.in);
    int n = Math.abs(sc.nextInt());
    int count = 0;

    do {
        count++;
        n /= 10;
    } while (n > 0);
    System.out.println(count);
}

void problem8() {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int rev = 0;

    while (n != 0) {
        rev = rev * 10 + n % 10;
        n /= 10;
    }
    System.out.println("Reverse: " + rev);
}

void problem9() {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    double pi = 0;

    for (int i = 0; i < n; i++)
        pi += Math.pow(-1, i) / (2 * i + 1);

    pi *= 4;
    System.out.printf("Value: %.5f%n", pi);
}

void problem10() {
    Random r = new Random();
    int heads = 0, tails = 0;

    for (int i = 0; i < 100; i++) {
        if (r.nextBoolean())
            heads++;
        else
            tails++;
    }
    System.out.println("Heads: " + heads);
    System.out.println("Tails: " + tails);
}

void problem11() {
    Scanner sc = new Scanner(System.in);
    Random r = new Random();
    int secret = r.nextInt(50) + 1;

    for (int i = 0; i < 5; i++) {
        int guess = sc.nextInt();

        if (guess < secret)
            System.out.println("Too low.");
        else if (guess > secret)
            System.out.println("Too high.");
        else {
            System.out.println("Correct!");
        }
    }
}


void problem12() {
    Scanner sc = new Scanner(System.in);
    int year = sc.nextInt();

    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
        System.out.println("Leap year");
    else
        System.out.println("Not a leap year");
}



