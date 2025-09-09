package in.sal.learn_spring_aop.business;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.learn_spring_aop.annotation.TrackTime;
import in.sal.learn_spring_aop.data.DataService1;

@Service
public class BusinessService1
{
	@Autowired
	private DataService1 dataService1;
	
	@TrackTime //This annotation is custom annotation
	public int calculateMax()
	{
		int[] data = dataService1.retrieveData();
		
		//throw new RuntimeException("Something went wrong!");
		try {
			Thread.sleep(30);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return Arrays.stream(data).max().orElse(0);
	}
}
