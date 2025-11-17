	package com.repository;
	
	import java.util.List;

import javax.transaction.Transactional;
	
	import org.springframework.orm.hibernate5.HibernateTemplate;
	import org.springframework.stereotype.Repository;
	
	import com.entity.Login;
	
	@Repository
	public class LoginRepository {
		//database communiction
		//autowired HibernateTemplate
		private HibernateTemplate hibernateTemplate;
	
		public HibernateTemplate getHibernateTemplate() {
			return hibernateTemplate;
		}
	
		public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
			this.hibernateTemplate = hibernateTemplate;
		}
		//--------------------------------------------------------------------------------
		//----------save method-----------------------------------------------------------
		@Transactional
		public void saveLoginaCredentials(Login login) {
			this.hibernateTemplate.save(login);
		}
		//---------------------------------------------------------------------------------
		//------------get login credentials------------------------------------------------
		public List<Login> getAlloginCredentials() {
			List<Login> listOfLogin = this.hibernateTemplate.loadAll(Login.class);
			return listOfLogin;
		}
	}
