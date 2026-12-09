//引入字典和输出的头文件
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //有五个功能 分别是 1借书 2还书 3查询 4退出 5添加图书
        //先要建立一个字典 这个arraylist用来存书
        ArrayList<book> books = BookData.init();//从 BookData 里把准备好的书拿过来
        Scanner sc = new Scanner(System.in);//创建一个扫描器对象 用来接收用户输入
        int choice;//定义一个变量 用来存储用户选择的功能
        System.out.println("欢迎使用图书管理系统");
        System.out.println("1.借书");
        System.out.println("2.还书");
        System.out.println("3.查询");
        System.out.println("4.退出");
        System.out.println("5.添加图书");
        System.out.println("请输入您的选择：");
        System.out.println("haozirenlaile");
        choice = sc.nextInt();//接收用户输入的功能选择
        switch (choice) {
            case 1:
                System.out.println("您选择了借书");
                System.out.println("请输入要借的图书id：");
                //这个时候先判断是否有这本书在字典中 然后判断这本书是否被借走 如果还在字典中是false 就可以被借走
                int bookId = sc.nextInt();//接收用户输入的图书id
                //book b = new book(bookId, "", false);
                for (book b : books) {//相当于一个循环吧
                    if (b.getId() == bookId) {//输入进去的id和已有的id进行比较
                        if (!b.isBorrowed()) {
                            b.jieshu();//借书
                            System.out.println("借书成功");
                            break;
                        } else {
                            System.out.println("这本书已被借走");
                            break;
                        }
                    }
                }
                break;
            case 2:
                System.out.println("您选择了还书");
                //这个时候先判断是否有这本书在字典中 然后判断这本书是否被借走 如果还在字典中是true 就可以被还
                //只需要改变字典里这本书的状态 也就是isBorrowed从true变成false 这个时候要输入还书id
                int backBookId = sc.nextInt();//接收用户输入的还书id
                for (book b : books) {
                    if (b.getId() == backBookId) {
                        if (b.isBorrowed()) {
                            b.back();//还书
                            System.out.println("还书成功");
                            break;
                        } else {
                            System.out.println("这本书未被借走");
                            break;
                        }
                    }
                }
                break;
            case 3:
                System.out.println("您选择了查询");
                //在books里找是否有这本书 如果有 就输出这本书的信息 如果没有 就输出没有
                int queryBookId = sc.nextInt();//接收用户输入的查询id
                int ok = 0;//0表示还没找到 1表示找到了
                for (book b : books) {
                    if (b.getId() == queryBookId) {
                        System.out.println("这本书的信息是：" + b.getId() + " " + b.getName() + " " + b.isBorrowed());
                        ok = 1;//找到了 打个标记
                        break;//找到了就不用再往下看了
                    }
                }
                //循环全部走完之后才下结论：ok还是0 说明一本都没找到
                if (ok == 0) {
                    System.out.println("没有这本书");
                }
                break;
            case 4:
                System.out.println("您选择了退出");
                System.out.println("谢谢使用");
                System.exit(0);//退出程序
                break;
            case 5:
                System.out.println("您选择了添加图书");
                //这个时候要输入图书id和图书名称
                int addBookId = sc.nextInt();//接收用户输入的图书id
                String addBookName = sc.next();//接收用户输入的图书名称
                books.add(new book(addBookId, addBookName, false));//添加图书
                System.out.println("添加图书成功");
                break;
            default:
                System.out.println("您输入的功能选择有误");
                System.out.println("请重新输入");
                break;
        }
        sc.close();//关闭扫描器对象
        System.out.println("程序结束");
        // System.exit(0);//退出程序
    }
}