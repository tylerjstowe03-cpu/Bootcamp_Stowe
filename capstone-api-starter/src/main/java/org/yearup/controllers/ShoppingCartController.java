package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService; }

    @GetMapping
    public ShoppingCart getCart(Principal principal) {
        int userId = userService.getIdByUsername(principal.getName());
        return shoppingCartService.getByUserId(userId); }

    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(Principal principal, @PathVariable int productId) {
        int userId = userService.getIdByUsername(principal.getName());
        ShoppingCart cart = shoppingCartService.addProduct(userId, productId);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart); }

    @PutMapping("/products/{productId}")
    public ShoppingCart updateProduct(Principal principal, @PathVariable int productId, @RequestBody ShoppingCartItem item) {
        int userId = userService.getIdByUsername(principal.getName());
        return shoppingCartService.updateProduct(userId, productId, item.getQuantity()); }

    @DeleteMapping
    public ShoppingCart clearCart(Principal principal) {
        int userId = userService.getIdByUsername(principal.getName());
        shoppingCartService.clearCart(userId);
        return shoppingCartService.getByUserId(userId); }
}
