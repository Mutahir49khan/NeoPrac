package in.ameya.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ameya.entity.HeaderTbl;
@Repository
public interface HeaderRepository extends JpaRepository<HeaderTbl, Long> {

}
