package br.com.hrcsystems.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.hrcsystems.model.TemplateModel;

@Repository
public interface TemplateRepository extends CrudRepository<TemplateModel, Long>{

}