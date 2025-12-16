package com.tcs.service;

import java.util.List;

import com.tcs.client.OrderClient;
import com.tcs.dto.OrderResponse;
import com.tcs.entity.User;

public interface UserService {
    
	User addUser(User user);
	List<User> getAllUser();
	User getUserById(long id);
	User updateUserbyId(long id,User user);
	String deleteUserById(long id);
	List<OrderResponse> getAllOrders(long id);
	OrderResponse getOrderById(long id);
	
	
}
