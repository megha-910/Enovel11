package com.example.demo.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Novel;

@Repository
public interface Cartitemrepo extends JpaRepository<CartItem,Long>{

	 List<CartItem> findByCartId(Long cartId);

	    Optional<CartItem> findByCartIdAndNovelId(Long cartId, Long novelId);

	    void deleteByCartId(Long cartId);

		Optional<CartItem> findByCartAndNovel(Cart cart, Novel novel);

      
}
