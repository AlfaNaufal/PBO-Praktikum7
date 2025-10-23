// ****************************************************************
// MathUtils.java
//
// Provides static mathematical utility functions.
//
// ****************************************************************
public class MathUtils{
//-------------------------------------------------------------
// Returns the factorial of the argument given
//-------------------------------------------------------------
    public static int factorial(int n){
        if (n < 0) {
            throw new IllegalArgumentException("Faktorial tidak terdefinisi untuk angka negatif.");
        }

        if (n > 16) {
            throw new IllegalArgumentException("Argumen terlalu besar (maks 16), menyebabkan overflow.");
        }
        int fac = 1;
        for (int i=n; i>0; i--)
        fac *= i;
        return fac;
    }
}