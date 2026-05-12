package es.uniovi.reflection.obj56.noncompliant.bad_wrappers;

import es.uniovi.reflection.obj56.noncompliant.GetteredMutableRef;
import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicNonFinalField;

public class BadWrapperGetteredMutableRef extends GetteredMutableRef {

    @Override
    public PublicNonFinalField getFinalMutableRef() {
        return finalMutableRef;
    }
}
