package dao;

import java.util.Scanner;

import dto.StudentDto;

// Data Access Object
//public class StudentDaoimp1 implements StudentDao {
	
	private List<StudentDto> list= new ArrayList<StudentDto>();
	
	
	Scanner sc = new Scanner(System.in);
    /*
	private StudentDto students[] = {  // dummy data
		new StudentDto("홍길동", 24, 172.1, 90, 80, 85),
		new StudentDto("성춘향", 15, 154.3, 90, 90, 95),
		new StudentDto("일지매", 22, 180.2, 85, 75, 90),
	};//배열은선언과 동시에 사용할 수있지만 더미데이터는 
	셀렉트는 동일인물을 다 찾아야한다
	private int count;
	*/
	public StudentDaoimp1() {
		//students = new StudentDto[10];
//		count = 3;
	}
	
	public void insert() {
		System.out.println("학생정보 추가 >>");
		
		System.out.print("이름 = ");
		String name = sc.next();
		
		System.out.print("나이 = ");
		int age = sc.nextInt();
		
		System.out.print("키 = ");
		double height = sc.nextDouble();
		
		System.out.print("국어 = ");
		int kor = sc.nextInt();
		
		System.out.print("영어 = ");
		int eng = sc.nextInt();
		
		System.out.print("수학 = ");
		int math = sc.nextInt();
		
//		students[count] = new StudentDto(name, age, height, kor, eng, math);
//		count++;
		
		StudentDto dto=newStudentdto(name,age,height, kor, eng,math);
		Sysout
	}
	
	public void delete() {	// 이름 -> "", 나이 -> 0
		System.out.println("학생정보 삭제입니다");
		
		int index = search();//search형 함수
		
		if(index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
		}else {
			students[index].setName("");
			students[index].setAge(0);
			students[index].setHeight(0.0);
			students[index].setKor(0);
			students[index].setEng(0);
			students[index].setMath(0);
			
			System.out.println("학생정보를 삭제하였습니다");
		}
	}
	
	public void select() {	// 이름 -> 출력
		System.out.println("학생정보를 검색합니다");
		// 이름입력
		System.out.print("이름 = ");
		String name = sc.next();
		
		// 배열 -> index
		int index = -1;
		for (int i = 0; i < students.length; i++) {
			if(name.equals(students[i].getName())){
				index = i;
				break;
			}
		}
		
		if(index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
		}
		else {
//			System.out.println(students[index].toString());
			
			for(StudentDto )
		}
	}
	public void update() {	// 이름 -> 수정: 국어, 수학, 영어
		System.out.println("학생정보 수정입니다");
		
		int index = search();
		
		if(index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
			return;
		}
		
		System.out.println("수정할 데이터를 입력해 주세요");
		System.out.print("국어 = ");
		int kor = sc.nextInt();
		
		System.out.print("영어 = ");
		int eng = sc.nextInt();
				
		System.out.print("수학 = ");
		int math = sc.nextInt();
		
//		students[index].setKor(kor);
//		students[index].setEng(eng);
//		students[index].setMath(math);
		
		StudentDto dto= list.get(index);
		dto.setKor(Kor);//객체를 바꾸는게아니라 값을 바꾼다 
		dto.setKor(eng);
		dto.setKor(math);
		
		System.out.println("데이터를 수정하였습니다");
	}
	
	public void top() {
		System.out.println("과목에 대한 top 점수와 학생명을 출력합니다");
		
		System.out.print("원하는 과목의 번호입력(국어(1),영어(2),수학(3)) = ");
		int number = sc.nextInt();
				
		/*if(number == 1) { // 국어
			int max = students[0].getKor();
			for (int i = 0; i < students.length; i++) {
				if(students[i].getKor() > max) {
					max = students[i].getKor();//최고점수를 받는 index로 받는다
				}
			}*/
						
			for (int i = 0; i < students.length; i++) {
				if(max == students[i].getKor()) {
					System.out.print("국어의 최고 점수는 " + max + "이고 ");
					System.out.println("학생의 이름은 " + students[i].getName() + "입니다");
				}//점수가 동일한 점수일때는 이방법쓴다
			}		*/
			int max=list.get(0).getkor();
			int top_index=0;
			for (int i =0;i<list.size(); i++) {
				if(list.get(i).getKor().max) {
					max =list.get(i).getKor();
					top_index=i;
				}
			}
			System.out.println("");
	}
		
				
             //	비교
			//완전한 1등을 찾을때 좋음

	
		else if(number == 2) { // 영어
			
		}
		else if(number == 3) { // 수학
			
		}		
	}
	
	public void sum_avg() {
		System.out.println("학생점수의 총점과 평균입니다");
		for (int i = 0; i < students.length; i++) {
			int sum = students[i].getKor() + students[i].getEng() + students[i].getMath();
			double avg = Math.round( ((double)sum / 3) * 10 ) / 10;
			System.out.println(students[i].getName() + "> 총점:" + sum + " 평균:" + avg);
		}
	}
	
	
	public int search() {
		// 이름입력
		System.out.print("이름 = ");
		String name = sc.next();
		
		// 배열 -> index
//		int index = -1;
//		for (int i = 0; i < students.length; i++) {
//			if(name.equals(students[i].getName())){
//				index = i;
//				break;
//			}
//		}
		
		//리스트는 하나만 사용안해도 된다
	    for (int i=0; i< list.size(); i++) {
	    	StudentDto dto =list.get(i);
	    	
	    	
		for (int i =0<list.size()) {
			
		}
			
		
		return index;
	}
	
	public void allprint() {
		for (StudentDto dto : list) {
//			if(dto != null && !dto.getName().equals("")) {
//				System.out.println(dto.toString());
			}
		}
	}
	
	
	System.out.println("list의 길이:"+alist.size());
	
	int number=alist.get(1);//int number 변수선언하기
	


