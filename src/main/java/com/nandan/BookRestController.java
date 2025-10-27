package com.nandan;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookRestController {

	@GetMapping(value = "/book",
			produces =  {"application/xml", "application/json"}
	)
	public Book getBook() {
		Book book = new Book();
		book.setId(101);
		book.setName("Java");
		book.setPrice(130.54);
		return book;

	}
	
	@PostMapping(value = "/book",
			consumes = {"application/xml", "application/json"}
			)
	public ResponseEntity<String> saveBook(@RequestBody Book b){
		System.out.println(b);
		String msgString = "Record Saved..!!!";
		return new ResponseEntity<>(msgString, HttpStatus.CREATED);
		
		
		
	}

}
