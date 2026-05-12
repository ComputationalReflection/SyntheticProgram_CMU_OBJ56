package es.uniovi.reflection.obj56.noncompliant;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.SetterableMutableType;

public class ExposedSetterableField {
 SetterableMutableType setterableMutableField=new SetterableMutableType();

    public SetterableMutableType getSetterableMutableField() {
        return setterableMutableField;
    }
}
