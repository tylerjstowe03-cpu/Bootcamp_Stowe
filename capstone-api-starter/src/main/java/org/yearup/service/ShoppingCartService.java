package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService; }

    public ShoppingCart getByUserId(int userId) {
        ShoppingCart cart = new ShoppingCart();

        for (CartItem row : shoppingCartRepository.findByUserId(userId)) {
            Product product = productService.getById(row.getProductId());
            if (product != null) {
                ShoppingCartItem item = new ShoppingCartItem();
                item.setProduct(product);
                item.setQuantity(row.getQuantity());
                cart.add(item); }
        }
        return cart; }

    public ShoppingCart addProduct(int userId, int productId) {
        if (productService.getById(productId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");

        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (item == null) {
            item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1); }
        else {
            item.setQuantity(item.getQuantity() + 1); }
        shoppingCartRepository.save(item);
        return getByUserId(userId); }

    public ShoppingCart updateProduct(int userId, int productId, int quantity) {
        if (quantity < 1)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be at least 1");

        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (item == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product is not in the cart");

        item.setQuantity(quantity);
        shoppingCartRepository.save(item);
        return getByUserId(userId); }

    @Transactional
    public void clearCart(int userId) {
        shoppingCartRepository.deleteByUserId(userId); }
}
