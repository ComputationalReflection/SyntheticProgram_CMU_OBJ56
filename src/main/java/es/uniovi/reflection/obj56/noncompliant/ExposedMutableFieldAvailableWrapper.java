package es.uniovi.reflection.obj56.noncompliant;

public class ExposedMutableFieldAvailableWrapper {

    private ExposedNonPublicArrayField mutableAttr;

    public ExposedNonPublicArrayField getMutableAttr() {
        return mutableAttr;
    }
}
