package es.uniovi.reflection.obj56.noncompliant;

public class ExposedModifiableFieldAcrossGetters {

private GetteredMutableRef firstGetteredField;

    public GetteredMutableRef getFirstGetteredField() {
        return firstGetteredField;
    }
}
