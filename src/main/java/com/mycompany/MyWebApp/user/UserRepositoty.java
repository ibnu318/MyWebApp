package com.mycompany.MyWebApp.user;

import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;

public interface UserRepositoty extends CrudRepository<User, Integer> {
	public long countById(Integer id);

	Object findAll(Sort id);
}
