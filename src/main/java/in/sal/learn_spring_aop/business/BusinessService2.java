package in.sal.learn_spring_aop.business;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.learn_spring_aop.data.DataService2;

@Service
public class BusinessService2
{
	@Autowired
	private DataService2 dataService2;
	
	public int calculateMin()
	{
		int[] data = dataService2.retrieveData();
		
		//throw new RuntimeException("Something went wrong!");
		try {
			Thread.sleep(30);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return Arrays.stream(data).min().orElse(0);
	}
}
