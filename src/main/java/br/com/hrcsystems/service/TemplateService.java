package br.com.hrcsystems.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.hrcsystems.bean.TemplateBean;
import br.com.hrcsystems.model.TemplateModel;
import br.com.hrcsystems.repository.TemplateRepository;

@Service
public class TemplateService {

	/* @ 
	 * Default CRUD para Template
	 *  
	 */	
	@Autowired
	TemplateRepository templateRepository;
	
	public List<TemplateBean> findAll() {
		Iterable<TemplateModel> list = templateRepository.findAll();
		List<TemplateBean> templates = new ArrayList<TemplateBean>();
		for (TemplateModel model : list) {
			TemplateBean bean = new TemplateBean();
			bean.setId(model.getId());
			bean.setDescription(model.getDescription());
			templates.add(bean);
		}
		return templates;
	}

}