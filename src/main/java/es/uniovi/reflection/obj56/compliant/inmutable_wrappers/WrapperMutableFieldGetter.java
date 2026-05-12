package es.uniovi.reflection.obj56.compliant.inmutable_wrappers;

import es.uniovi.reflection.obj56.noncompliant.ExposedNonPublicArrayField;

import java.util.Arrays;

public class WrapperMutableFieldGetter extends ExposedNonPublicArrayField {
@Override
    public int[] getArray() {
        return Arrays.copyOf(super.getArray(),super.getArray().length); // 2º WrapperMutableFieldGetter THIS USE on super ID, 3º WrapperMutableFieldGetter THIS USE on super ID
    }

}
