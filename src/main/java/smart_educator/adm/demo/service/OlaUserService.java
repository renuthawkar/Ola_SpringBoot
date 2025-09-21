package smart_educator.adm.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;

import smart_educator.adm.demo.entity.OlaUser;

public interface OlaUserService {

	 public OlaUser addUser(OlaUser olaUser);
	 public List<OlaUser> getAllUser();
	 public OlaUser getUserById(int id);
	 public OlaUser updateUser(int id,OlaUser olaUser);
	 public void deleteUserById(int id);

}
