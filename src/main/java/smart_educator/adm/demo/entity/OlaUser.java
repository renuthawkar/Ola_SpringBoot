package smart_educator.adm.demo.entity;

import org.springframework.beans.factory.annotation.Value;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
public class OlaUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	@Column(name = "USER_ID")
	@Value("${my.value}")
	private int userId;
//	@Column(name = "USER_NAME")
	private String name; 
//	@Column(name = "USER_CITY")
	private String city;
	public OlaUser() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OlaUser(int userId, String name, String city) {
		super();
		this.userId = userId;
		this.name = name;
		this.city = city;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "OlaUser [userId=" + userId + ", name=" + name + ", city=" + city + "]";
	}
}
