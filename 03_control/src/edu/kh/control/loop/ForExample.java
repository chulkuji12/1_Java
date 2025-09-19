package edu.kh.control.loop;

import java.util.Scanner;

//기능 제공용 클래스
public class ForExample {
	Scanner sc = new Scanner(System.in);

	public void ex1() {
		// 1에~10까지 콘솔에 출력하기

		for (int i = 1; i <= 10; i++) {
			// 수행될 코드 (반복 수행될 코드)
			System.out.printf("%d\n", i);
		}
	}

	public void ex2() {

		// 영어 알파벳 A부터 z까지 한줄로 출력
		for (int i = 'A'; i <= 'Z'; i++)
			{System.out.print((char) i);}
		
		System.out.println("\n===========================");
		for(char i = 'A'; i <='Z';i++) {
			System.out.print(i);
		}

	}
	public void ex3() {
		//1부터 입력받은 수까지 1씩 증가하며 출력
		System.out.print("번호 입력 : ");
		int input=sc.nextInt();
		
		for(int i = 1; i<=input;i++) {
			System.out.println(i);
		}
		
	}
	public void ex4() {
		//정수 5개를 입력받아서 합계 구하기
		//[실행화면]
		int sum=0;
		System.out.println("정수 5개를 입력해주세요");
		for (int i=1; i<=5; i++) {
			System.out.println("입력 " + i + ":");
			int input =sc.nextInt();
			sum += input;
					
		}
		System.out.print("합계 : " +sum);
	}
	public void ex5() {
		//1부ㅠ터 20까지 1씩 증가하면서 출력
		// 단, 입력받은 수의 배수는 양쪽에 () 표시
		//[실행화면]
		// 괄호를 표시할 배수 : 3
		// 1 2 (3) 4 5 (6) 7 8 (9)...20
		
		System.out.print("괄호를 표시할 배수: ");
		int input=sc.nextInt();
		
		for(int i=1; i<=20; i++) {
			if(i%input==0) {
				System.out.printf("(%d) ",i);
			}else {
				System.out.print(i+ " ");
			}
				
		}
		
	}
	public void ex6() {
		//구구단출력
		//2~9 사이 수를 하나 입력받아
		//해당 단을 출력
		// 단, 입력받은 수가 2~9사이 숫자가 아니라면
		//"잘못 입력하셨습니다" 출력
		
		System.out.print("2~9사이의 정수를 입력해주세요(구구단 출력) :");
		int input=sc.nextInt();
		
		if(input>9 || input<2) {
			System.out.print("잘못 입력하였습니다");
		}else {for(int i=1; i<=9; i++) {
			System.out.printf("%d X %d = %d \n" ,input, i, input*i);
			
		}
			
		}
	}
	public void ex7() {
		//숫자 세기 count
		// 1부터 20까지 1씩 증가하면서
		// 입력 받은 수 의 배수의 총 개수 출력
		// 입력 받은 수의 배수의 합계 출력
		// 배수 입력: 3
		// 3 6 9 12 15 18 : 6개
		// 3의 배수 합계 : 63
		String result = "";//배수를 나열할 문자열 변수
		System.out.print("배수 입력 : ");
		int input=sc.nextInt();
		int sum=0,count=0;
		for (int i=1; i<=20; i++) {
			if(i%input==0) {//배수 일때
				result += i + " ";
				//result = result + (i+ " ");
				//       =   " "  + (3 + " "); 
				//  "3 " =  "" + "3"
				//          "3" + 6 + "";
				//      "3 6 9 12 15 18
//	1			System.out.print(i + " ");
				count++;
				sum +=i;
			}
		}
//1		System.out.println(": " + count);
//	1	System.out.printf("%d의 배수 합계 : %d", input,sum);
	System.out.printf("%s : %d개\n", result, count);
	System.out.printf("%d의 배수 합계 : %d", input, sum);
		
	}
	public void ex8() {
		// 구구단 모두 출력하기
		for(int i=2; i<=9; i++) {
			for(int j=1; j<=9; j++) {
				System.out.printf("%d X %d = %2d ",i,j,i*j);
			}
			System.out.println();
		}
	}
	
}
