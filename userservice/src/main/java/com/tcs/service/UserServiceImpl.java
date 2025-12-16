package com.tcs.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.client.OrderClient;
import com.tcs.dto.OrderResponse;
import com.tcs.entity.User;
import com.tcs.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {

	
	UserRepository repo;
	OrderClient oclient;
	

	public UserServiceImpl(UserRepository repo,OrderClient oclient){
		this.oclient = oclient;
		this.repo = repo;
		
	}
	 
	@Override
	public User addUser(User user) {
		
		return repo.save(user) ;
	}

	@Override
	public List<User> getAllUser() {
		
		return repo.findAll();
	}

	@Override
	public User getUserById(long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public User updateUserbyId(long id, User user) {
	    User existingUser = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found with id " + id));

	    existingUser.setUserName(user.getUserName());
	    existingUser.setEmail(user.getEmail());
	    existingUser.setContactNo(user.getContactNo());
	    return repo.save(existingUser);
	}


	@Override
	public String deleteUserById(long id) {

	    if (!repo.existsById(id)) {
	        return "Id does not exist";
	    }

	    repo.deleteById(id);

	    return "Deleted successfully";
	}

	@Override
	public List<OrderResponse> getAllOrders(long id) {
	    return oclient.getAllOrdersByUserId(id);
	}

	@Override
	public OrderResponse getOrderById(long id ) {
		
		return oclient.getOrderByOrderid(id);
	}

}
