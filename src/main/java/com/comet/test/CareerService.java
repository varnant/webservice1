package com.comet.test;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CareerService {
	
	public List<Career> getCareers(){
		Career obj1=new Career("Developer","Java","Coding-Technical");
		Career obj2=new Career("Developer","Python","Coding-Technical");
		Career obj3=new Career("Developer","Node","Coding-Technical");
		Career obj4=new Career("Excutive","Cloud","no coding-technical");
		Career obj5=new Career("executive","hr","no coding non tecthnical");
		return List.of(obj1,obj2,obj3,obj4,obj5);
		
		
	}

}
//List<Career> allcareers=new ArrayList()<>;
//List<Career> alldata=Arrays.asList()