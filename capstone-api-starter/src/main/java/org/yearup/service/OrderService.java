package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderService  {

    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    public OrderService(OrderRepository orderRepository, OrderLineItemRepository orderLineItemRepository, ShoppingCartService shoppingCartService, ProfileService profileService) {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService; }

    @Transactional
    public Order checkout(int userId)  {
        ShoppingCart cart = shoppingCartService.getByUserId(userId);
        if (cart.getItems().isEmpty())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Your shopping cart is empty");

        Profile profile = profileService.getByUserId(userId);
        if (profile == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");

        Order order = new Order();
        order.setUserId(userId);
        order.setDate(LocalDateTime.now());
        order.setAddress(profile.getAddress());
        order.setCity(profile.getCity());
        order.setState(profile.getState());
        order.setZip(profile.getZip());
        order.setShippingAmount(BigDecimal.ZERO);
        order = orderRepository.save(order);

        for (ShoppingCartItem cartItem : cart.getItems().values()) {
            Product product = cartItem.getProduct();
            OrderLineItem lineItem = new OrderLineItem();
            lineItem.setOrderId(order.getOrderId());
            lineItem.setProductId(product.getProductId());
            lineItem.setSalesPrice(product.getPrice());
            lineItem.setQuantity(cartItem.getQuantity());
            lineItem.setDiscount(BigDecimal.ZERO);
            lineItem.setProduct(product);
            lineItem = orderLineItemRepository.save(lineItem);
            order.getLineItems().add(lineItem); }

        shoppingCartService.clearCart(userId);
        return order; }
}

