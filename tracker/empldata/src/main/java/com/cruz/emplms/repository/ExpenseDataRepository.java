package com.cruz.emplms.repository;

import com.cruz.emplms.entity.ExpenseData;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface ExpenseDataRepository extends CrudRepository<ExpenseData, Long> {

    List<ExpenseData> findByCategory(String category);

}