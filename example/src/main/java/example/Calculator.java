package example;

public class Calculator {
	
	public void doOperate(int n1, int n2, IOperator iOperator) {
		
		iOperator.operate(n1, n2);
	}

}
