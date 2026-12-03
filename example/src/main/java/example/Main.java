package example;

import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		/*
		TransportationWalk transportationWalk = new TransportationWalk();
		
		transportationWalk.move();
		*/
		
		GenericXmlApplicationContext ctx = 
				new GenericXmlApplicationContext("classpath:applicationContext.xml");
		
		TransportationWalk transportationWalk = 
				ctx.getBean("transportationWalk", TransportationWalk.class);
		AddCal addCal = ctx.getBean("addCal", AddCal.class);
		Calculator calculator = ctx.getBean("calculator", Calculator.class);
		
		transportationWalk.move();
		calculator.doOperate(20, 10, addCal);
		addCal.operate(20, 10);
		
		
		
		ctx.close();
		
	}
	
}
