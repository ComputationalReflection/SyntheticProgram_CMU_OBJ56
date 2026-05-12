package es.uniovi.reflection.obj56.noncompliant.not_in_result;

public class ArrayMutated {

    private int[][] array;

    public void setArray(int val, int i, int j){
        array[i][j] = val;
    }
}
