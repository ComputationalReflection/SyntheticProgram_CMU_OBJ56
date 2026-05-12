package es.uniovi.reflection.obj56.noncompliant.bad_wrappers;

import es.uniovi.reflection.obj56.noncompliant.not_in_result.SetterableMutableType;

public class BadWrapperSetterableMutableType extends SetterableMutableType {

@Override
public void mutate(){
    throw new UnsupportedOperationException();
}


    public void mutate(int a){
        super.mutate();
    }
}
