package com.lpu.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Component
public class CollageDAO {
	@Autowired
	
	
	private EntityManagerFactory emf;
	
	public void saveCollage(Collage collage) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(collage);
		et.commit();
		}
}
