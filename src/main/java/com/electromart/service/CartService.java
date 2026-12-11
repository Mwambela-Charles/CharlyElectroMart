
package com.electromart.service;

import com.electromart.repository.CartRepository;
import com.electromart.repository.CartRetrievalRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class CartService {

    private final CartRepository cartRepository;
    private final CartRetrievalRepository cartRetrievalRepository;

    public CartService() {
        this.cartRepository = new CartRepository();
        this.cartRetrievalRepository =
                new CartRetrievalRepository();
    }

    public int createCart(int customerId) throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID."
            );
        }

        return cartRepository.createCart(customerId);
    }

    public void addProductToCart(int cartId, int productId,
                                 int quantity, double unitPrice)
            throws SQLException {

        if (cartId <= 0 || productId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid cart or product ID."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero."
            );
        }

        if (!Double.isFinite(unitPrice) || unitPrice < 0) {
            throw new IllegalArgumentException(
                    "Invalid product price."
            );
        }

        cartRepository.addCartItem(
                cartId, productId, quantity, unitPrice
        );
    }

    public void removeProductFromCart(int cartId, int productId)
            throws SQLException {

        if (cartId <= 0 || productId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid cart or product ID."
            );
        }

        cartRepository.removeCartItem(cartId, productId);
    }

    public BigDecimal calculateCartTotal(int cartId)
            throws SQLException {

        if (cartId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid cart ID."
            );
        }

        List<Map<String, Object>> items =
                cartRetrievalRepository.getCartItems(cartId);

        BigDecimal total = BigDecimal.ZERO;

        for (Map<String, Object> item : items) {

            BigDecimal subtotal =
                    (BigDecimal) item.get("subtotal");

            if (subtotal != null) {
                total = total.add(subtotal);
            }
        }

        return total;
    }

    public void displayCart(int cartId) throws SQLException {

        if (cartId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid cart ID."
            );
        }

        cartRetrievalRepository.displayCartItems(cartId);

        System.out.println(
                "Cart Total: KES " + calculateCartTotal(cartId)
        );
    }

    public void clearCart(int cartId) throws SQLException {

        if (cartId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid cart ID."
            );
        }

        cartRepository.clearCartItems(cartId);

        System.out.println(
                "Shopping cart cleared successfully."
        );
    }
}
