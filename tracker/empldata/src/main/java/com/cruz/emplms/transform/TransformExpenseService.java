package com.cruz.emplms.transform;

import com.cruz.emplms.entity.ExpenseData;
import com.cruz.emplms.model.Expense;

public interface TransformExpenseService {

	ExpenseData toEntity(Expense expense);
	Expense toModel(ExpenseData data);
}
