package br.com.hrcsystems.service;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DatabaseService {

	/*
	 * Efetua a busca de dados pertinentes as informações das tabelas como campos e comentários
	 *  
	 */
	
	@Autowired
	private EntityManager entityManager;

	public String findTableComment(String name) {
		StringBuilder view = new StringBuilder();
		view.append(" SELECT obj_description(oid), RELNAME ");
		view.append("   FROM pg_class ");
		view.append("  WHERE RELNAME in  ( ");
		view.append("        SELECT table_name FROM INFORMATION_SCHEMA.tables  ");
		view.append("         WHERE table_schema = 'public' ");
		view.append("           AND table_name = :name ");
		view.append("                    ) ");

		Query query = this.entityManager.createNativeQuery(view.toString());
		query.setParameter("name", name);
		Object[] cc = (Object[]) query.getSingleResult();	
		String result = cc[0].toString();
		return result;
	}

	public List<String> findTableColumnsComment(String name) {
		List<String> results = new ArrayList<String>();
		StringBuilder view = new StringBuilder();
		view.append(" 	SELECT pgd.description ");
		view.append(" 	  FROM pg_catalog.pg_statio_all_tables as st ");
		view.append(" 	inner join pg_catalog.pg_description pgd on ( ");
		view.append(" 	    pgd.objoid = st.relid ) ");
		view.append(" 	inner join INFORMATION_SCHEMA.columns c on ( ");
		view.append(" 	    pgd.objsubid   = c.ordinal_position and ");
		view.append(" 	    c.table_schema = st.schemaname and ");
		view.append(" 	    c.table_name   = st.relname ) ");		
		view.append(" 	 WHERE table_name = :name ");
		view.append(" 	   AND table_schema = 'public' ");

		Query query = this.entityManager.createNativeQuery(view.toString());
		query.setParameter("name", name);
		List<?> cc = query.getResultList();
		for (Object object : cc) {
			results.add(object.toString());
		}
		return results;
	}

	public List<String> findTableColumnsName(String name) {
		List<String> results = new ArrayList<String>();
		StringBuilder view = new StringBuilder();
		view.append(" 	SELECT c.column_name ");
		view.append(" 	  FROM pg_catalog.pg_statio_all_tables as st ");
		view.append(" 	inner join pg_catalog.pg_description pgd on ( ");
		view.append(" 	    pgd.objoid = st.relid ) ");
		view.append(" 	inner join INFORMATION_SCHEMA.columns c on ( ");
		view.append(" 	    pgd.objsubid   = c.ordinal_position and ");
		view.append(" 	    c.table_schema = st.schemaname and ");
		view.append(" 	    c.table_name   = st.relname ) ");		
		view.append(" 	 WHERE table_name = :name ");
		view.append(" 	   AND table_schema = 'public' ");

		Query query = this.entityManager.createNativeQuery(view.toString());
		query.setParameter("name", name);
		List<?> cc = query.getResultList();
		for (Object object : cc) {
			results.add(object.toString());
		}
		return results;
	}

}