package edu.kh.op.practice;

import java.util.Scanner;

public class OperatorPractice {
	Scanner sc = new Scanner(System.in);
	public void practice1() {
		
		System.out.println("인원 수를 입력해주세요");
		
		
		int input1 = sc.nextInt();
		
		System.out.println("사탕 개수를 입력해주세요");
		
		int input2 = sc.nextInt();
		
		System.out.printf("1인당 사탕 개수 : %d", input2/input1);
		System.out.printf("남은 사탕 개수 : %d", input2%input1);
		
	}
	public void practice2() {
//		메소드 명 : public void practice2(){}
//		키보드로 입력 받은 값들을 변수에 기록하고 저장된 변수 값을 화면에 출력하여 확인하세요.
//
//		ex.
//		이름 : 홍길동
//		학년(정수만) : 3
//		반(정수만) : 4
//		번호(정수만) : 15
//		성별(남학생/여학생) : 남학생
//		성적(소수점 아래 둘째 자리까지) : 85.75
//		3학년 4반 15번 홍길동 남학생의 성적은 85.75이다.
		
		System.out.println("이름 : ");
		String input1 = sc.nextLine(); 
		System.out.println("학년(정수만) :");
		int input2 = sc.nextInt(); 
		System.out.println("반(정수만) :");
		int input3 = sc.nextInt();
		System.out.println("번호(정수만) :");
		int input4 = sc.nextInt();
		sc.nextLine();
		System.out.println("성별(남학생/여학생) :");
		String input5= sc.nextLine();
		System.out.println("성적(소수점 아래 둘째 자리까지) :");
		double input6= sc.nextDouble();
		
		System.out.printf("%d학년 %d반 %d번  %s %s의 성적은 %.2f이다.", input2, input3, input4, input1, input5, input6);
		
//		
	}
	public void practice3() {
//	메소드 명 : public void practice3(){}
//	국어, 영어, 수학에 대한 점수를 키보드를 이용해 정수로 입력 받고,
//	세 과목에 대한 합계(국어+영어+수학)와 평균(합계/3.0)을 구하세요.
//
//	[실행화면]
//	국어 : 60
//	영어 : 80
//	수학 : 40
//	합계 : 180
//	평균 : 60.0
		System.out.print("국어점수:\n");
		int input1= sc.nextInt();
		System.out.print("영어점수:\n");
		int input2= sc.nextInt();
		System.out.print("수학점수:\n");
		int input3= sc.nextInt();
		
		System.out.printf("합계 : %d\n", input1+ input2+ input3);
		double avg =(input1+ input2+ input3)/3.0;
		System.out.printf("평균 : %.2f\n", avg);
		
		// 각 과목이 40점 이상이고 
		//평균 60점 이상이어야 합격
		// 그 외 불합격 출력
		
		boolean result = (input1 >=40) && (input2 >= 40)&& (input3>=40)&& (avg >=60);
		System.out.println(result ? "합격" : "불합격");
	
	}
}
