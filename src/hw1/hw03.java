package hw1;

import java.util.Scanner;

public class hw03 {
	public static void main(String[] args) {
//	
//	int i;  // 宣告一個int變數
//	double d;  // 宣告一個double變數
//	Scanner sc = new Scanner(System.in);
//	System.out.println("請輸入:");
//	if(sc.hasNextInt()) {
//		// 系統判斷鍵盤輸入是否為int整數，結果為布林值
//		i = sc.nextInt();
//		// sc.nextInt()即會取得輸入的數字，並指定給i
//	}
//	if(sc.hasNextDouble()) {
//		// 系統判斷鍵盤輸入是否為double浮點數，結果為布林值
//		d = sc.nextDouble();
//		// sc.nextDouble()即會取得輸入的浮點數，並指定給d
//	}
	
// 第一題----------------------------------------------	
		
//		int a, b, c;
//		Scanner sc = new Scanner(System.in);
//		System.out.println("請輸入三個整數:");
//		if(sc.hasNextInt()) {
//			 a = sc.nextInt();
//			 b = sc.nextInt();
//			 c = sc.nextInt();
//		// 定義好再做判斷
//			if(a >= 0 && b >= 0 && c >= 0) {
//				if(a == b && b == c && a + b > c && b + c > a && a + c > b) {
//					System.out.println("正三角形");
//				}else if(a == b || b == c && a + b > c && b + c > a && a + c > b){
//					System.out.println("等腰三角形");
//				}else if(a != b && b != c && a + b > c && b + c > a && a + c > b) {
//					System.out.println("其它三角形");
//				}else {
//					System.out.println("不是三角形");
//				}
//			}Scanner close;
//		}

// 第二題----------------------------------------------
	
	
//	Scanner scanner = new Scanner(System.in);
//	int a = (int)(Math.random() * 10);
//	System.out.println("開始猜數子吧:");
//	
//	while(true) {
//		int b = scanner.nextInt();
//		
//		if(a == b) {
//			System.out.println("答對了!答案就是" + a);
//			break;
//		}else {
//			System.out.println("猜錯囉");
//		}
//	}Scanner close;
	
			
// 第三題----------------------------------------------
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("阿文...請輸入你討厭哪個數字");
		int hateNumber = scanner.nextInt();
		if(hateNumber >= 1 && hateNumber <= 9) {
			int totalCount = 0;
			for(int i = 1; i <= 49;i++) {
				if(i % 10 != hateNumber && i / 10 != hateNumber)
				System.out.print("\t" + i);
				totalCount++;
				if(totalCount % 7 == 0) {
					System.out.println();
				}
			}System.out.println("總共有" + totalCount + "個可以選");
		}else {
			return;
		}
		Scanner close;
	
	
	
	
	
	
	}
}
