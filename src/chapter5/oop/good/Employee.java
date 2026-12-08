package chapter5.oop.good;

// abstract가 붙는 순간 자기 스스로 객체 생성을 할 수 없다.
public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}
	
	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
	    return this.name;
	}

	public double getSalary() {
	    return this.salary;
	}
	
	// 하위 객체를 생성해서 Employee 타입에 대입하는 것은 된다.
	// 아래 첫번째는 오류가 난다.
	// public void manageSalary(double rate);
	public abstract void manageSalary(double rate);

}