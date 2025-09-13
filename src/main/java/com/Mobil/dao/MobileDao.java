package com.Mobil.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.Mobil.Entity.MobileEntity;
import com.Mobile.Respository.MobileRepository;

@Repository
public class MobileDao {       
@Autowired  
MobileRepository mr;  
public String postAll(List<MobileEntity> a) {
	mr.saveAll(a);
	return "saved succesfully";
}   
public List<MobileEntity> getAll() { 
	return mr.findAll();  
}               
public MobileEntity getId(Integer id) {
	return mr.findById(id).orElse(null);    
}
public String putvalue(MobileEntity m,Integer a) {    
MobileEntity x = mr.findById(a).get();
x.setBrand(m.getBrand());
x.setPrice(m.getPrice());  
x.setSize(m.getSize());
x.setColor(m.getColor());   
mr.save(x);
return "Updated succesfully";
}                              
public String patchvalue(Integer price,Integer id) {
	MobileEntity s = mr.findById(id).get();
	s.setPrice(price); 
	mr.save(s);
	return "Succesfuly changed";   
}
public String patch(MobileEntity m,Integer id) {
	MobileEntity d = mr.findById(id).get();
	d.setPrice(m.getPrice());    
	mr.save(d);                       
	return "Changed Succesfully";     
}
public String deleteId(MobileEntity j,Integer id) {
	MobileEntity h=mr.findById(id).get();
	h.setPrice(j.getPrice());
	mr.deleteById(id);
	return "Deleted Successfully";
 }
//public String delete() {
	//mr.deleteAll();    
	//return "Deleted Successfully";   
//}
public Integer getmax() {
	return mr.getmax();
}
public MobileEntity getVar(@PathVariable String a) {
	return mr.getVar(a);
}
public List<MobileEntity> getval(@PathVariable Integer id,@PathVariable Integer a) {
	return mr.getval(id,a);      
}
public MobileEntity getmd(@PathVariable String a) {
	return mr.getmd(a); 
}
public List<MobileEntity> getExcept(String a) {
	return mr.getExcept(a); 
}
public List<MobileEntity> getEx(Integer a) { 
	return mr.getEx(a);       
}
}