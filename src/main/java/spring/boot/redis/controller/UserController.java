package spring.boot.redis.controller;

import org.springframework.http.ResponseEntity;
import spring.boot.redis.dao.UserDao;
import spring.boot.redis.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserDao userDao;

	// create user
	@PostMapping("/create")
	public ResponseEntity<String> createUser(@RequestBody User user) {
		user.setUserId(UUID.randomUUID().toString());
		userDao.save(user);
		return ResponseEntity.ok("User created successfully with ID: " + user.getUserId());
	}

	// get user by id
    //a1087cba-f074-4af1-8dea-007f2e4b19a6 - sample userId
    //
	@GetMapping("/{userId}")
	public User getUserById(@PathVariable("userId") String userId) {
		return userDao.getById(userId);
	}

	// find all users
	@GetMapping("/allusers")
	public List<User> getAllUsers() {
        Map<Object, Object> all= userDao.findAll();
        return all.values().stream().map(obj -> (User) obj).toList();
	}

	// delete user by id
	@DeleteMapping("/{userId}")
	public String deleteUserById(@PathVariable("userId") String userId) {
		Long result = userDao.delete(userId);
		if (result != null && result > 0) {
			return "User deleted successfully with ID: " + userId;
		}
		else {
			return "User not found with ID: " + userId;
		}
	}

}
