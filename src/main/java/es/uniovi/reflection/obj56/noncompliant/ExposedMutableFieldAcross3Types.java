package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicFinalMutableRef;

public class ExposedMutableFieldAcross3Types {

    final PublicFinalMutableRef getteredMutableRef;

    public ExposedMutableFieldAcross3Types() {
        getteredMutableRef = new PublicFinalMutableRef();
    }

    public PublicFinalMutableRef getGetteredMutableRef() {
        return getteredMutableRef;
    }
}
