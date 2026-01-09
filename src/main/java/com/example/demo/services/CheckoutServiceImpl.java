package com.example.demo.services;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Customer;
import com.example.demo.entities.StatusType;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
@Getter
@Setter
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository, CartRepository cartRepository, CartItemRepository cartItemRepository) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // Retrieve the cart info from DTO
        Cart cart = purchase.getCart();

        // Debug statement to check cart contents
        System.out.println("Cart: " + cart);
        System.out.println("Cart items: " + purchase.getCartItems().size());

        // Check if the cart items are null or empty
        if (purchase.getCartItems().size() == 0) {
            System.out.println("Cart is empty or null");
            return new PurchaseResponse("Error: Cart is empty");
        } else {

            // Set customer and status
            cart.setCustomer(purchase.getCustomer());
            cart.setStatus(StatusType.ordered);

            // Debug statements to check the customer and status
            System.out.println("Customer: " + purchase.getCustomer());
            System.out.println("Cart Status: " + cart.getStatus());

            // Generate tracking number
            String orderTrackingNumber = generateOrderTrackingNumber();
            cart.setOrderTrackingNumber(orderTrackingNumber);

            // Populate and save
            Cart savedCart = cartRepository.saveAndFlush(cart);

            // Debug statement after save
            System.out.println("Cart saved: " + cart);

            for (CartItem cartItem : purchase.getCartItems()) {
                System.out.println("Cart items: " + cartItem);
                cartItem.setCart(savedCart);
                cartItemRepository.save(cartItem);
            }

            // Return a response
            return new PurchaseResponse(orderTrackingNumber);


        }
    }

    private String generateOrderTrackingNumber() {
        // Generate a random UUID
        return UUID.randomUUID().toString();
    }
}