package edu.kh.control.branch;

import java.util.Scanner;

public class Atm2 {
	Scanner sc=new Scanner(System.in);
	
	public void ex1(){
		int cash=10000;
		int input=0;
		System.out.println("===ATM 프로그램 시작===");
		System.out.printf("현재 잔액:%d\n",cash);
		
		
		while(input!=4) {
		System.out.println("메뉴를 선택하세요 :");
		System.out.println("1.입금하기");
		System.out.println("2.출금하기");
		System.out.println("3.잔액조회");
		System.out.println("4.종료");
		
		input=sc.nextInt();
		switch(input) {
		case 1 : System.out.println("입금할 금액을 입력하세요 :");
		         cash+=sc.nextInt();
		         System.out.printf("입금 완료! 현재 잔액:%d원",cash);break;
		         
		case 2 : System.out.println("출금할 금액을 입력하세요:\n");
		   if(cash<sc.nextInt()) {
			   System.out.printf("잔액부족 현재잔액은 %d원 입니다.\n", cash);
	 			continue;
		}else {
			cash -=sc.nextInt();
			System.out.printf("출금완료! 현재 잔액:%d원",cash);break;
		}
		case 3: 
			System.out.printf("현재 잔액은 %d입니다",cash);
		
		case 4:
			System.out.print("프로그램을 종료합니다.이용해주셔서 감사합니다"); break;
		
		default :
			System.out.print("잘못된 입력입니다. 1~4번중에서 선택하세요");
		
		}   
			
				
					
		}
		
		
	}
}
