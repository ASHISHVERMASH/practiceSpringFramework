package ConstructorInjection;

import java.util.List;

public class Person {
    private String name;
    private int personId;
    private Certificate certificate;
    private List<String> Address;

    /*we use constructor */

    public Person(String name, int personId , Certificate certificate , List<String> list) {
        this.name = name;
        this.personId = personId;
        this.certificate = certificate;
        this.Address = list;
    }

    @Override
    public String toString() {
        return this.name + " : " + this.personId + " {"+ this.certificate.name+"}"+ this.Address;
    }
}
