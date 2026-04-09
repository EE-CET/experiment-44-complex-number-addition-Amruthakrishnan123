import java.util.Scanner;

class Complex {
    int real;
    int imag;

    // TODO: parameterized constructor Complex(int real, int imag)
    public Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    // TODO: Method to add two complex numbers
    // I'll use a static method here as it's often cleaner for mathematical operations
    public static Complex add(Complex c1, Complex c2) {
        int resReal = c1.real + c2.real;
        int resImag = c1.imag + c2.imag;
        return new Complex(resReal, resImag);
    }
}

public class ComplexAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO: Read real1, imag1
        if (!sc.hasNextInt()) return;
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        
        // TODO: Read real2, imag2
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();
        
        // TODO: Create two Complex objects
        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);
        
        // TODO: Add them
        Complex result = Complex.add(c1, c2);
        
        // TODO: Print result in "real + imagi" format
        System.out.println(result.real + " + " + result.imag + "i");
        
        sc.close();
    }
}
