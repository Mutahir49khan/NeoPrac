package in.ameya.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ameya.entity.DtlTbl;
@Repository
public interface DetailRepository extends JpaRepository<DtlTbl, Long> {

}
