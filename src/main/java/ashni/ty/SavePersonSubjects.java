package ashni.ty;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SavePersonSubjects {
	public static void main(String[]args) {
	  EntityManagerFactory  entityManagerFactory =Persistence.createEntityManagerFactory("vikas");
      EntityManager  entityManager =entityManagerFactory.createEntityManager();
      EntityTransaction entityTransaction=entityManager.getTransaction();
      Subjects subject=new Subjects();
      subject.setCost(130);
      subject.setDuration("3months");
      subject.setName("java");
      
      Subjects  subject1=new Subjects();
      subject1.setCost(120);
      subject1.setDuration("1months");
      subject1.setName("Python");
      
      Subjects  subject2=new Subjects();
      subject.setCost(160);
      subject.setDuration("2weeks");
      subject.setName("Sql");
      
      Subjects  subject3=new Subjects();
      subject.setCost(190);
      subject.setDuration("3months");
      subject.setName("javascript");
      
      
      Trainer trainer=new Trainer();

      trainer.setName("anu");
       trainer.setExp(3);
      trainer.setGender("ME");
      trainer.setPhno(12345678);
      
      subject.setTrainer(trainer);
      subject1.setTrainer(trainer);
      subject2.setTrainer(trainer);
      subject3.setTrainer(trainer);
      
      entityTransaction.begin();
       entityManager.persist(subject);
       entityManager.persist(subject1);
       entityManager.persist(subject2);
       entityManager.persist(subject3);
       entityManager.persist(trainer);
       
       entityTransaction.commit();
}
}