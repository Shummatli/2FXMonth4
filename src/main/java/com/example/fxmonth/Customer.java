package com.example.fxmonth;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

public class Customer implements Serializable {
    private transient StringProperty customerId;
    private transient StringProperty name;
    private transient StringProperty email;
    private transient StringProperty phone;

    private Set<CustomerActivity> activities = new LinkedHashSet<>();

    public Customer(String customerId, String name, String email, String phone) {
        this.customerId = new SimpleStringProperty(customerId);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
    }

    public String getCustomerId() { return customerId.get(); }
    public StringProperty customerIdProperty() { return customerId; }

    public String getName() { return name.get(); }
    public StringProperty nameProperty() { return name; }

    public String getEmail() { return email.get(); }
    public StringProperty emailProperty() { return email; }

    public String getPhone() { return phone.get(); }
    public StringProperty phoneProperty() { return phone; }

    public Set<CustomerActivity> getActivities() { return activities; }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeUTF(getCustomerId());
        out.writeUTF(getName());
        out.writeUTF(getEmail());
        out.writeUTF(getPhone());
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.customerId = new SimpleStringProperty(in.readUTF());
        this.name = new SimpleStringProperty(in.readUTF());
        this.email = new SimpleStringProperty(in.readUTF());
        this.phone = new SimpleStringProperty(in.readUTF());
    }

    @Override
    public String toString() {
        return "Müştəri ID: " + getCustomerId() + ", Ad: " + getName();
    }
}