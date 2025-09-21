package smart_educator.adm.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import smart_educator.adm.demo.entity.OlaUser;
import smart_educator.adm.demo.service.OlaUserServiceImpl;

@RestController
@RequestMapping("/Ola")

public class OlaUserController {
//@RequestBody = json to pojo
// @ResponseBody = pojo to json  	
	@Autowired
	private OlaUserServiceImpl serviceImpl;

	@PostMapping("/addUser")
	@Scope("singleton")

	public ResponseEntity<OlaUser> addOlaUser(@RequestBody OlaUser olaUser) {

		OlaUser addOlaUser = serviceImpl.addUser(olaUser);

		return new ResponseEntity<OlaUser>(addOlaUser, HttpStatus.CREATED);

	}

	@GetMapping("/allUser")
	public List<OlaUser> getAllUser() {
		return serviceImpl.getAllUser();
	}

	@GetMapping("/getUserById/{id}")
	public ResponseEntity<OlaUser> getUserById(@PathVariable int id) {

		// localhost:8080/Ola/getUserById/1

		OlaUser getUserById = serviceImpl.getUserById(id);

		return new ResponseEntity<OlaUser>(getUserById, HttpStatus.OK);
	}

	@PutMapping("/updateUser/{id}")
	public ResponseEntity<OlaUser> updateUser(@PathVariable int id, @RequestBody OlaUser olaUser) {

		OlaUser updateUser = serviceImpl.updateUser(id, olaUser);

		return new ResponseEntity<OlaUser>(updateUser, HttpStatus.CREATED);

	}

	@DeleteMapping("/deleteUser/{id}")
	public void deleteUser(@PathVariable int id) {
		serviceImpl.deleteUserById(id);
	}

	
	 @PostMapping("/OlaTest") 
	    public String helloWorld() { 
	        
	        // Returning a simple "Hello World" response
	        return "Hello World"; 
	    } 
	
}
