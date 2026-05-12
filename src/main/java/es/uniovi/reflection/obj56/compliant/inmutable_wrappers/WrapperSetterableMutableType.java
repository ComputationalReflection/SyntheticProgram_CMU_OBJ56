package es.uniovi.reflection.obj56.compliant.inmutable_wrappers;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.SetterableMutableType;

public class WrapperSetterableMutableType extends SetterableMutableType {

@Override
public void mutate(){
    throw new UnsupportedOperationException();
}

}
