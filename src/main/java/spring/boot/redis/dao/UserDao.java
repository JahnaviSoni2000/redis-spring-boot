package spring.boot.redis.dao;

import spring.boot.redis.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDao {

	@Autowired
	private RedisTemplate<String, Object> redisTemplate;

	// hash key (address) - stored all objects
    // redis hash structure
    // key - USER
	private static final String KEY = "USER";

	// save user

	public User save(User user) {
		// ex - KEY, field, value
		// - USER, 101, {user object}
		redisTemplate.opsForHash().put(KEY, user.getUserId(), user);

		return user;
	}

	// get user by id
	public User getById(String userId) {
		User user= (User) redisTemplate.opsForHash().get(KEY, userId);
        if(user==null){
            throw new RuntimeException("User not found with ID: " + userId);
        }
        return user;
	}

	// find all users
	public Map<Object, Object> findAll() {
		return redisTemplate.opsForHash().entries(KEY);
	}

	// delete user by id
	public Long delete(String userId) {
		return redisTemplate.opsForHash().delete(KEY, userId);
	}

}
