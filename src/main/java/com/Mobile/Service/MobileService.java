package com.Mobile.Service;
 
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Globalexceptionhandler.AgeNotFoundException;
import com.Globalexceptionhandler.NameNotFoundException;
import com.Mobil.Entity.MobileEntity;
import com.Mobil.dao.MobileDao;

@Service
public class MobileService {
@Autowired                                                                       
MobileDao md;       
public String postAll(List<MobileEntity> a) {                           
	return md.postAll(a);        
}                                        
public List<MobileEntity> getAll() {   
	return md.getAll();     
}          
public MobileEntity getId(Integer id) {
	return md.getId(id);                                        
}               
public String putvalue(@RequestBody MobileEntity m,Integer a) {  
	return md.putvalue(m,a);   
}     
public String patchvalue(Integer price, Integer id) {   
	return md.patchvalue(price,id);     
}   
public String patch(@RequestBody MobileEntity m,Integer id) { 
	return md.patch(m,id);     
}                                                                           
public String deleteId(MobileEntity j,Integer id) {     
return md.deleteId(j, id); 
}                 
//public String delete() { 
	//md.delete();                                 
	//return "All Records Deleted Successfully";           
		//	}
public MobileEntity getMax() {
	List<MobileEntity> x = md.getAll();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();  
}
public List <MobileEntity> getbr() { 
	List<MobileEntity> x = md.getAll();
	return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand).reversed()).collect(Collectors.toList());   
}
public Long count() {
	List<MobileEntity> x = md.getAll();
	return x.stream().map(z->z.getColor()).distinct().count();     
}
public Integer getmax() {
	return md.getmax();
}
public MobileEntity getVar(@PathVariable String a) {     
	return md.getVar(a);   
}
public List<MobileEntity> getval(@PathVariable Integer id,@PathVariable Integer a) {  
	return md.getval(id,a);  
}
public MobileEntity getmd(String a) {
	return md.getmd(a);
}
public List<MobileEntity> getExcept(String a)throws NameNotFoundException {
	List<MobileEntity> x = md.getExcept(a);
 if(x.isEmpty()) {
	 throw new NameNotFoundException("Not Found");   
 }       
 else {
	 return md.getExcept(a);
 }
			}  
public List<MobileEntity> getEx(Integer a) throws AgeNotFoundException {
	List<MobileEntity> x = md.getEx(a);
	if(x.isEmpty()) {
		throw new AgeNotFoundException("Not Related"); 
	}
	else {
		return md.getEx(a);   
		
		
	}
}
}