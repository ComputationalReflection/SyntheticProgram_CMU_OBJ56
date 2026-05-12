package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicNonFinalField;

public class GetteredMutableRef {

    protected PublicNonFinalField finalMutableRef=new PublicNonFinalField();

    public PublicNonFinalField getFinalMutableRef() {
        return finalMutableRef; //First computed USE (in InterPDG) from  ATTR to USE -> without analysis-> OK
    }
}
