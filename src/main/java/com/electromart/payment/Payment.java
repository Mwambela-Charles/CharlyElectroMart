
package com.electromart.payment;

public interface Payment {

    boolean processPayment(double amount);

    String getPaymentMethod();

    String getTransactionReference();///this helps to track transactions, issue receipts, perform audits
}
/**
 * Packages help organize code, avoid naming conflict, group related classes and interface
 * An interface is a blueprint that specifies what methods a class must have,without providing their implementation
 * This is a java interface that defines common operations that every payment method must implement.
 * For another class to implement the methods in this interface then it must use the override keyword
 *POLYMORPHISM =>(many forms) It allows one interface or parent type to refer to objects of different classes and automatically execute the correct implementation.
 *
 */