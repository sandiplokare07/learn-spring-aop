package in.sal.learn_spring_aop.data;

import org.springframework.stereotype.Repository;

import in.sal.learn_spring_aop.annotation.TrackTime;

@Repository
public class DataService2
{
	@TrackTime
	public int[] retrieveData()
	{
		try {
			Thread.sleep(30);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return new int[] {1111,222,333,444,255};
	}
}
