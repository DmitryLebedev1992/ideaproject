package web.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import web.entity.Employee;

import java.util.List;
import org.hibernate.query.Query;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    @Transactional
    public List<Employee> getAllEmployees() {
        
        TypedQuery<Employee> query = entityManager.createQuery("SELECT e FROM Employee e"
                , Employee.class);
        
        return query.getResultList();
    }
    
//    @Override
//    public List<Employee> getAllEmployees() {
//        Session session = sessionFactory.getCurrentSession();
//        List<Employee> allEmployees = session.createQuery("from Employee"
//                        , Employee.class)
//                .getResultList();
//
//        System.out.println(allEmployees);
//
//        return allEmployees;
//    }
    
    @Override
    public void saveEmployee(Employee employee) {
        if (employee.getId() == 0) {
            entityManager.persist(employee); // Новый объект
        } else {
            entityManager.merge(employee);  // Обновление существующего
        };
    }
    
    @Override
    public Employee getEmployee(int id) {
        return entityManager.find(Employee.class, id);
    }
    
    @Override
    public void deleteEmployee(int id) {
        // ✅ Удаляем через загруженный объект
        Employee employee = entityManager.find(Employee.class, id);
        if (employee != null) {
            entityManager.remove(employee);
        }
    
    }
    
//    @Override
//    public void deleteEmployee(int id) {
//        Session session = sessionFactory.getCurrentSession();
//        Query<Employee> query = session.createQuery("" +
//                "delete from Employee where id=:employeeId");
//
//        query.setParameter("employeeId", id);
//        query.executeUpdate();
//
//    }
    
    
}
