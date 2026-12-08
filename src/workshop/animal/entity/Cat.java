package workshop.animal.entity;

public class Cat extends Animal implements Pet {
	private String name;
	
	// 부모를 받아와야 하기에 super(다리수);
	public Cat(String name) {
		super(4);
		this.name = name;
	}
	
	public Cat() {
		this("");
		//super(4);
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public void setName(String name) {
		this.name = name;		
	}

	@Override
	public void play() {
		System.out.println("고양이는 장화를 신고 놀아요!");		
	}

	@Override
	public void eat() {
		System.out.println("고양이는 생선을 먹어요!");		
	}
	
}