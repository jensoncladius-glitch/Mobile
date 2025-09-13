package com.Mobil.Controller;
import java.util.List;
               
//import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Globalexceptionhandler.AgeNotFoundException;
import com.Globalexceptionhandler.NameNotFoundException;
import com.Mobil.Entity.MobileEntity;
import com.Mobile.Service.MobileService;


  
	@RestController 
	@RequestMapping(value="/mob/api")
	public class MobileController {  
	@Autowired   
		MobileService ms;
	@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<MobileEntity>a) {   
		return ms.postAll(a);
		}
	@GetMapping(value="/getvalue")   
	public List<MobileEntity> getAll() {  
		return ms.getAll();  
		   
	}
	@GetMapping(value="/getval/{id}") 
	public MobileEntity getId(@PathVariable Integer id) {
		return ms.getId(id);      
	}
	   
	@PutMapping(value="/getId/{a}") 
	public String putvalue(@RequestBody MobileEntity m,@PathVariable Integer a) {
		return ms.putvalue(m,a);
	}   
		    
	@PatchMapping(value="/update/{price}/{id}")
	public String patchvalue(@PathVariable Integer price,@PathVariable Integer id) {
		return ms.patchvalue(price,id);
	}    
	@PatchMapping(value="getId/{id}")  
	public String patch(@RequestBody MobileEntity m,@PathVariable Integer id) {
		return ms.patch(m,id);
	}     
	@DeleteMapping(value="/deleteValue/{id}")
	public String deleteId(@RequestBody MobileEntity j,@PathVariable Integer id) {
		return ms.deleteId(j,id);   
}
	//@DeleteMapping(value="/deleteval")
	//public String delete() {  
		//return ms.delete();
	//}  
	@GetMapping(value="/getmax")
	public MobileEntity getMax() {   
		return ms.getMax();
	}
	@GetMapping(value="/getbrand")
	public List<MobileEntity> getbr() {    
		return ms.getbr();
	}
	@GetMapping(value="/getcolor")
	public Long count() {   
		return ms.count();  
		}
	@GetMapping(value="/getMax")
	public Integer getmax() {
		return ms.getmax();
	}
	@GetMapping(value="/getvar/{a}")
	public MobileEntity getVar(@PathVariable String a) {
		return ms.getVar(a);  
	}
	@GetMapping(value="/getval/{id}/{a}")
	public List<MobileEntity> getval(@PathVariable Integer id,@PathVariable Integer a) {
		return ms.getval(id,a);
	}
	@GetMapping(value="/getmtd/{a}")
	public MobileEntity getmd(@PathVariable String a) { 
		return ms.getmd(a);
}
	
	 @GetMapping(value="/getName/{a}")
	 public List<MobileEntity> getExcept(@PathVariable String a) throws NameNotFoundException {
		 return ms.getExcept(a);
	 }     @GetMapping(value="/getAge/{a}")
	 public List<MobileEntity> getEx(@PathVariable Integer a) throws AgeNotFoundException {
		 return ms.getEx(a);       
	 }    
	}   
	
	
	
	
	