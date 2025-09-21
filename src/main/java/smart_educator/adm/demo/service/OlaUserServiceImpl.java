package smart_educator.adm.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import smart_educator.adm.demo.entity.OlaUser;
import smart_educator.adm.demo.repo.OlaUserRepository;

@Service
public class OlaUserServiceImpl implements OlaUserService {
	
	@Autowired
	private OlaUserRepository olaUserRepository;

	@Override
	public OlaUser addUser(OlaUser olaUser) {
		OlaUser addUser = olaUserRepository.save(olaUser);
		return addUser;
	}

	@Override
	public List<OlaUser>getAllUser() {
		return olaUserRepository.findAll();
	}

	@Override
	public OlaUser getUserById(int id) {
	   OlaUser getOlaUser = olaUserRepository.findById(id).
	    		orElseThrow(() -> new IllegalArgumentException("Please Enter Valid Ola User Id.."));
        return getOlaUser;	
	}
	

	@Override
	public OlaUser updateUser(int id, OlaUser olaUser){
		OlaUser existingUser = olaUserRepository.findById(id).
				orElseThrow(()-> new IllegalArgumentException("Please check enter User Id.."));
		
		existingUser.setName(olaUser.getName());
		existingUser.setCity(olaUser.getCity());
		
		return olaUserRepository.save(existingUser);
	}

	@Override
	public void deleteUserById(int id) {
		OlaUser deleteUser = olaUserRepository.findById(id).
				orElseThrow(()-> new IllegalArgumentException("Please check enter User Id.."));
		olaUserRepository.delete(deleteUser);
	}

}
