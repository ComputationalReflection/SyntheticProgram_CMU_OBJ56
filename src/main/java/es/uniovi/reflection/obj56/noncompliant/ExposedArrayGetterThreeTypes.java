package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.PublicFinalFieldExposingArray;

public class ExposedArrayGetterThreeTypes {

    private PublicFinalFieldExposingArray publicFinalFieldExposingArray = new PublicFinalFieldExposingArray();

    public PublicFinalFieldExposingArray getP() {
        return publicFinalFieldExposingArray;
    }
}
