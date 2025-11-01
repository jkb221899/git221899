import java.util.Scanner;

public class MaxOfThree1899 {
    public static void main(String[] args) {
        // 创建 Scanner 对象用于接收用户输入
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("请输入三个整数（以空格或回车分隔）：");
        
        // 读取三个整数
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int max;
        // 计算最大值
        if(a>b && a>c)
            max=a;
        if(b>a && b>c)
            max=b;
        if(c>b && c>a)
            max=c;                  
        // 输出结果
        System.out.println("最大的整数是：" + max);
        
        // 关闭 Scanner（可选）
        scanner.close();
    }
}