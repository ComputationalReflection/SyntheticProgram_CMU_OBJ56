package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicFinalArrayField;

public class ExposedMutableFieldNoWrapper {

    private PublicFinalArrayField mutableAttr;

    public PublicFinalArrayField getMutableAttr() {
        return mutableAttr;
    }
}
