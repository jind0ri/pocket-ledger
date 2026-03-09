package com.cruz.emplms.transform;

import com.cruz.emplms.entity.ExpenseData;
import com.cruz.emplms.model.Expense;
import org.springframework.stereotype.Service;

@Service
public class TransformExpenseServiceImpl implements TransformExpenseService {

    public ExpenseData toEntity(Expense e) {
        ExpenseData d = new ExpenseData();
        d.setId(e.getId());
        d.setTitle(e.getTitle());
        d.setAmount(e.getAmount());
        d.setCategory(e.getCategory());
        d.setPaymentMethod(e.getPaymentMethod());
        d.setDate(e.getDate());
        d.setNotes(e.getNotes());
        d.setImagePath(e.getImagePath());
        return d;
    }

    public Expense toModel(ExpenseData d) {
        Expense e = new Expense();
        e.setId(d.getId());
        e.setTitle(d.getTitle());
        e.setAmount(d.getAmount());
        e.setCategory(d.getCategory());
        e.setPaymentMethod(d.getPaymentMethod());
        e.setDate(d.getDate());
        e.setNotes(d.getNotes());
        e.setImagePath(d.getImagePath());
        return e;
    }
}