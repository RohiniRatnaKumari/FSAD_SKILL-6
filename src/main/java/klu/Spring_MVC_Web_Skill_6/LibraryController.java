package klu.Spring_MVC_Web_Skill_6;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/library")
public class LibraryController {
	List<Book> booklist =new ArrayList<>();
	//@ResponseBody
	@GetMapping("/welcome")
	public String display() {
		return "Welcome Library";
	}
	//@ResponseBody
	@GetMapping("/count")
	public int totalcount() {
		return 10000;
	}
	@GetMapping("/price")
	public double price() {
		return 500;
	}
	@GetMapping("/books")
	public String display1() {
		List<String> list =new ArrayList<>();
		list.add("Fullstack Book");
		list.add("Frontend Book");
		list.add("Operating Systems");
		return list;
		
	}
	@GetMapping("/books/{id}")
	public int  display2(@PathVariable("id")int uid) {
		return uid;
	}
	@GetMapping("/search")
	public String display3(@RequestParam("title") String utitle) {
		return utitle;
		
	}
	@GetMapping("/author/{name}")
	public String display4(@PathVariable("name")String uname) {
		return uname;
	}
	@PostMapping("/addbook")
	public String addBook(@RequestBody Book b) {
		booklist.add(b);
		return "Book is added";
	}
	@GetMapping("/viewbooks")
	public List<Book> viewBooks(){
		return booklist;
	}

}
