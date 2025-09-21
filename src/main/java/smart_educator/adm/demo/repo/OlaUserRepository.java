package smart_educator.adm.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import smart_educator.adm.demo.entity.OlaUser;

public interface OlaUserRepository extends JpaRepository<OlaUser,Integer> {

}
