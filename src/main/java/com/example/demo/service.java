package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public interface service {

	public void savestudent();

	public void findstudentrecord();

	public void DeleteById();

	public void UpdateById();

	public void findallStudents();

	public void DeleteAllRecords();
}
