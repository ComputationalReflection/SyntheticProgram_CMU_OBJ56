package es.uniovi.reflection.obj56.noncompliant.not_in_result;

public class SetterableMutableType {

int setterable;

public void mutate(){
    setSetterable(0);
}


 void setSetterable(int i){
    setterable=i;
}

}
