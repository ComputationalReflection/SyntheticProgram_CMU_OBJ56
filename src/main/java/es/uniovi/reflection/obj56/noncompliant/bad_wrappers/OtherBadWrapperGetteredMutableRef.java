package es.uniovi.reflection.obj56.noncompliant.bad_wrappers;

import es.uniovi.reflection.obj56.noncompliant.GetteredMutableRef;
import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicNonFinalField;

public class OtherBadWrapperGetteredMutableRef extends GetteredMutableRef {

    public PublicNonFinalField getFinalMutableReffff() {
        return new PublicNonFinalField();
    }
}
