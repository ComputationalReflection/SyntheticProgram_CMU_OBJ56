package es.uniovi.reflection.obj56.compliant.inmutable_wrappers;

import es.uniovi.reflection.obj56.noncompliant.GetteredMutableRef;

public class NonExposedModifiableFieldAcrossGetters {

private GetteredMutableRef compFirstGetteredField;

    GetteredMutableRef getCompFirstGetteredField() {
        return compFirstGetteredField;
    }
}
