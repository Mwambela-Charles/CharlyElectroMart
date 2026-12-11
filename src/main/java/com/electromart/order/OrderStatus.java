///we use enum in this program instead of plain text to avoid inconsistent status values


package com.electromart.order;

public enum OrderStatus {

    PENDING,
    CONFIRMED,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
