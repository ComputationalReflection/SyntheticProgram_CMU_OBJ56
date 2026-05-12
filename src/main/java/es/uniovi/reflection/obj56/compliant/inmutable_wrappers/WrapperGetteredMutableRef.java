package es.uniovi.reflection.obj56.compliant.inmutable_wrappers;

import es.uniovi.reflection.obj56.noncompliant.GetteredMutableRef;
import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicNonFinalField;

public class WrapperGetteredMutableRef extends GetteredMutableRef {

    @Override
    public PublicNonFinalField getFinalMutableRef() {
        return new PublicNonFinalField();
    }
}
