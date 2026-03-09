package com.cruz.emplms.serviceimpl;

import com.cruz.emplms.entity.ExpenseData;
import com.cruz.emplms.model.Expense;
import com.cruz.emplms.repository.ExpenseDataRepository;
import com.cruz.emplms.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired
    private ExpenseDataRepository repository;

    // ✅ GET ALL
    @Override
    public List<Expense> getAll() {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                .map(this::toModel) // FIXED (not convertToModel)
                .collect(Collectors.toList()); // FIXED (not toList())
    }

    // ✅ GET BY ID
    @Override
    public Expense getById(Long id) {
        ExpenseData data = repository.findById(id).orElseThrow();
        return toModel(data);
    }

    // ✅ SAVE
    @Override
    public Expense save(Expense expense) {
        ExpenseData data = toEntity(expense);
        return toModel(repository.save(data));
    }

    // ✅ UPDATE
    @Override
    public Expense update(Long id, Expense expense) {
        ExpenseData data = repository.findById(id).orElseThrow();

        data.setTitle(expense.getTitle());
        data.setAmount(expense.getAmount());
        data.setCategory(expense.getCategory());
        data.setDate(expense.getDate());
        data.setNotes(expense.getNotes());
        data.setImagePath(expense.getImagePath());

        return toModel(repository.save(data));
    }

    // ✅ DELETE
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // ================= MAPPERS =================

    private Expense toModel(ExpenseData d) {
        Expense e = new Expense();
        e.setId(d.getId());
        e.setTitle(d.getTitle());
        e.setAmount(d.getAmount());
        e.setCategory(d.getCategory());
        e.setDate(d.getDate());
        e.setNotes(d.getNotes());
        e.setImagePath(d.getImagePath());
        return e;
    }

    private ExpenseData toEntity(Expense e) {
        ExpenseData d = new ExpenseData();
        d.setId(e.getId());
        d.setTitle(e.getTitle());
        d.setAmount(e.getAmount());
        d.setCategory(e.getCategory());
        d.setDate(e.getDate());
        d.setNotes(e.getNotes());
        d.setImagePath(e.getImagePath());
        return d;
    }
}
