package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.ArrayMutated;

public class ExposedArrayMutatorField {

    private ArrayMutated a = new ArrayMutated();

    public ArrayMutated getA() {
        return a;
    }
}
