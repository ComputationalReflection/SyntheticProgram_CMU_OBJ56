package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.ExposedSetterableField;

public class ExposedSetterableFieldAcross2Types {
 ExposedSetterableField setterableMutableField=new ExposedSetterableField();

    public ExposedSetterableField getSetterableMutableField() {
        return setterableMutableField;
    }
}
