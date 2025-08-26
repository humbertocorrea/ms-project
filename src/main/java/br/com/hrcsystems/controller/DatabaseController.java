package br.com.hrcsystems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.hrcsystems.service.DatabaseService;

@RestController
@RequestMapping("/database")
public class DatabaseController {

	@Autowired
	DatabaseService databaseService;

	@RequestMapping(path = "/table", method = RequestMethod.GET, produces = org.springframework.http.MediaType.APPLICATION_JSON_VALUE)
	public String findTableComment(@RequestParam("name") String name) {
		System.out.println("findTableComment");
		String comment = databaseService.findTableComment(name);
		return comment;
	}

	@RequestMapping(path = "/columns", method = RequestMethod.GET, produces = org.springframework.http.MediaType.APPLICATION_JSON_VALUE)
	public List<String> findTableColumnsComment(@RequestParam("name") String name) {
		System.out.println("findTableColumnsComment");
		List<String> comment = databaseService.findTableColumnsComment(name);
		return comment;
	}
	
	@RequestMapping(path = "/name", method = RequestMethod.GET, produces = org.springframework.http.MediaType.APPLICATION_JSON_VALUE)
	public List<String> findTableColumnsName(@RequestParam("name") String name) {
		System.out.println("findTableColumnsName");
		List<String> comment = databaseService.findTableColumnsName(name);
		return comment;
	}
}
