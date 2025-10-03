package spring.boot.redis.models;

import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User implements Serializable {

	private String userId;

	private String name;

	private String email;

	private int age;

}
