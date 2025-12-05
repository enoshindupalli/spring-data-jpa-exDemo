package com.enosh.spring_data_jpa_ex;

import com.enosh.spring_data_jpa_ex.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaExApplication.class, args);

        StudentRepo repo = context.getBean(StudentRepo.class);
        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        Student s3 = context.getBean(Student.class);
        Student s4 = context.getBean(Student.class);

//        s1.setRollNo(101);
//        s1.setName("Enosh");
//        s1.setMarks(93);
//
//        s2.setRollNo(102);
//        s2.setName("Joshua");
//        s2.setMarks(95);
//
//        s3.setRollNo(103);
//        s3.setName("akash");
//        s3.setMarks(80);
//
//        s4.setRollNo(104);
//        s4.setName("keeriti");
//        s4.setMarks(85);
//
//        repo.save(s2);
//        repo.save(s3);



        System.out.println(repo.findByName("Enosh"));

	}

}
