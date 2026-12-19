package ru.yaropolov.MySpringBoot2Dbase.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.yaropolov.MySpringBoot2Dbase.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}