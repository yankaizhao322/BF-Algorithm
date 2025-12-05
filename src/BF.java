import java.util.Scanner;

public class BF {
public static void main(String[] args) {
	Memory my = new Memory();
	Scanner in = new Scanner(System.in);
	System.out.println("请输入初始内存大小：");
	int Memorysize = in.nextInt();
	my.Memory(Memorysize);
	
	while(true) {
		System.out.println("请输入要分配内存还是要释放内存");
		System.out.println("1 分配内存 2 释放内存");
		int n =in.nextInt();
	switch(n) {

		case 1:{
		System.out.println("请输入要分配的内存大小");
	
		int size = in.nextInt();
		my.bestFit(size);
		my.showPartition();
		break;
				}
		case 2:{
			System.out.println("输入想要释放内存的分区号");
			int id = in.nextInt();
			my.collection(id);
			my.showPartition();
			break;
			   }
				}
				}
										}	

					}

