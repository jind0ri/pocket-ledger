package com.cruz.emplms.service;

import java.util.List;
import com.cruz.emplms.model.Expense;

public interface ExpenseService {

	List<Expense> getAll();
	Expense getById(Long id);
	Expense save(Expense expense);
	Expense update(Long id, Expense expense);
	void delete(Long id);
}
