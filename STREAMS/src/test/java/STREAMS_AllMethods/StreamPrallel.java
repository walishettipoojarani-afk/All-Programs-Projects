package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;

class Student
{
	int score;
	String name;
	
	Student(String name,int score)
	{
		this.name = name;
		this.score = score;
	}
	public String getName()
	{
		return this.name;
	}
	public int getScore()
	{
		return this.score;
	}

}
public class StreamPrallel {

	public static void main(String[] args) 
	{
		List<Student> studlist = Arrays.asList(new Student ("Mia",39),
											   new Student ("Jia",42),
											   new Student ("Harsh",52),
											   new Student ("Kanha",99),
											   new Student ("Radha",88),
											   new Student ("Kalya",79),
											   new Student ("Kali",50));
		studlist.stream().filter(s->s.getScore()>50).forEach(m->System.out.println(m.getName()+" "+m.getScore()));
		
	}

}
