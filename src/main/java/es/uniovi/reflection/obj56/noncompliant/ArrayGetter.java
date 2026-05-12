package es.uniovi.reflection.obj56.noncompliant;

public class ArrayGetter {

    final Object[][] matrix = new Object[10][10];

    public Object[][] getMatrix(){
        if(matrix!=null)
            return matrix;
        throw new IllegalStateException("Null matrix");
    }
}
