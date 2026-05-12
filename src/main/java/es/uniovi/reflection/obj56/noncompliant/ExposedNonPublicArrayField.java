package es.uniovi.reflection.obj56.noncompliant;

public class ExposedNonPublicArrayField {

    final int[] array={};


    public int[] getArray() {
        return array;
    }
}
