package edu.kh.array.practice.service;

import java.util.Scanner;

public class PracticeService {
	
	Scanner sc=new Scanner(System.in);
	public void practice1(){
//	메소드명: public void practice1(){}
//	길이가9인배열을선언및할당하고,1부터9까지의값을반복문을이용하여
//	순서대로배열의각인덱스요소에대입하고출력한후
//	짝수번째인덱스값의합을출력하세요. (0 번째인덱스는짝수로취급)
//	 [실행화면]
//	 1 2 3 4 5 6 7 8 9
//	짝수번째인덱스합: 2
		int[] even=new int[9];
		int sum=0;
		for(int i=0;i<even.length;i++) {
		even[i]=i+1;
		System.out.print(even[i]+ " ");
		if(i%2==0) {
			sum+=even[i];
		}
		}
		System.out.print("\n 짝수번째인 덱스 합 : "+sum );
 	}
	public void practice2(){
//	메소드명: public void practice2(){}
//	길이가9인배열을선언및할당하고,9부터1까지의값을반복문을이용하여
//	순서대로배열의각인덱스요소에대입하고출력한후
//	홀수번째인덱스값의합을출력하세요. (0 번째인덱스는짝수로취급)
//	 [실행화면]
//	 9 8 7 6 5 4 3 2 1 
//	홀수번째인덱스합: 2
		
		int[]odd=new int[9];
		int sum=0;
		for(int i=0;i<odd.length;i++) {
			odd[i]=9-i;
			System.out.print(odd[i]+" ");
			if(i%2==1) {
				sum+=odd[i];
			}
			
		}
		System.out.print("\n 짝수번째인 덱스 합 : "+ sum);
		
	}
	
	public void practice3() {
		
//		메소드명: public void practice3(){}
//		사용자에게입력받은양의정수만큼배열크기를할당하고
//		1부터입력받은값까지배열에초기화한후출력하세요.
//		 [실행화면]
//		양의정수: 
		
		
	System.out.print("양의 정수 : ");
	int input=sc.nextInt();
		int []arr=new int[input];
		System.out.println();
		for(int i=0; i<arr.length;i++) {
			arr[i]=i+1;
			System.out.print(arr[i]+" ");
		}
	}
	public void practice4(){
//	메소드명: public void practice4(){}
//	정수5개를입력받아배열을초기화하고
//	검색할정수를하나입력받아배열에서같은수가있는인덱스를찾아출력.
//	배열에같은수가없을경우“일치하는값이존재하지않습니다“ 출력
//	[실행화면1]
//	입력0: 5
//	입력1 : 8
//	입력2 : 9
//	입력3 : 10
//	입력4 : 4
//	검색할값: 8
//	인덱스: 1
//	 [실행화면2]
//	입력0 : 5
//	입력1 : 8
//	입력2 : 9
//	입력3 : 10
//	입력4 : 4
//	검색할값: 1
//	일치하는값이존재하지않습니다
//	
		
		int []arr= new int[5];
		int count=0;
		for(int i=0;i<arr.length;i++) {
			System.out.printf("입력%d : \n",i);
			arr[i]=sc.nextInt();
		}
		System.out.print("검색할 값: \n");
		int input=sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if (input==arr[i]) {
				count++;}}
		if (count>0){
			System.out.print("인덱스 : " + count);
		}else {
			System.out.print("일치하는 값이 존재하지 않습니다");
		}
		
	}
	public void practice5(){
//	메소드명: public void practice5(){}
//	문자열을입력받아문자하나하나를배열에넣고검색할문자가문자열에몇개들어가있는지
//	개수와몇번째인덱스에위치하는지인덱스를출력하세요.
//	 [실행화면]
//	문자열: application
//	문자: i
//	 application에i가존재하는위치(인덱스) : 4 8 
//	i개수: 2
//	
		System.out.print("문자열: ");
		String input=sc.nextLine();		
		char[]arr=new char[input.length()];
		
		for (int i = 0; i<arr.length; i++) {
			arr[i]=input.charAt(i);
		}
		System.out.print("문자 :");
		char input2=sc.next().charAt(0);
		
		int count=0;
		for(int i=0; i< arr.length; i++) {
			if(input2==arr[i]) {
				count++; System.out.print(i+" "); 
				
				}
		
	}
		System.out.print("\ni개수: " + count);
	}
	
	public void practice6() {
		
//		메소드 명 : public void practice6(){}
//		사용자가 배열의 길이를 직접 입력하여 그 값만큼 정수형 배열을 선언 및 할당하고
//		배열의 크기만큼 사용자가 직접 값을 입력하여 각각의 인덱스에 값을 초기화 하세요.
//		그리고 배열 전체 값을 나열하고 각 인덱스에 저장된 값들의 합을 출력하세요.
//
//		[실행 화면]
//		정수 : 5
//		배열 0번째 인덱스에 넣을 값 : 4
//		배열 1번째 인덱스에 넣을 값 : -4
//		배열 2번째 인덱스에 넣을 값 : 3
//		배열 3번째 인덱스에 넣을 값 : -3
//		배열 4번째 인덱스에 넣을 값 : 2
//		4 -4 3 -3 2
//		총 합 : 2
		
		System.out.print("정수 : ");
		int input=sc.nextInt();
		int []arr=new int [input];
		
		for(i=0;i<)
		
		
	}
}
