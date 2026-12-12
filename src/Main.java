//引入字典和输出的头文件
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //有五个功能 分别是  1.添加学生 2.查询学生 3.删除学生 4.修改学生信息 5.退出系统
        //先要建立一个字典 这个arraylist用来存学生
        ArrayList<student> students = studentdata.init();//从 studentdata 里把准备好的学生拿过来
        Scanner sc = new Scanner(System.in);//创建一个扫描器对象 用来接收用户输入
        while (true) {
            System.out.println("学生管理系统");
            System.out.println("1.添加学生");
            System.out.println("2.查询学生");
            System.out.println("3.删除学生");
            System.out.println("4.修改学生信息");
            System.out.println("5.退出系统");
            System.out.println("请输入您的选择：");
            int choice = sc.nextInt();//接收用户输入的功能选择
            switch (choice) {
                case 1:
                    System.out.println("您选择了新增学生");
                    System.out.println("请输入要新增的学生id：");
                    String addId = sc.next();//接收用户输入的学生id
                    //先判断这个id是否已经存在，存在就不能重复添加
                    if (findById(students, addId) != null) {
                        System.out.println("这个学生已存在，不能重复添加");
                        break;
                    }
                    System.out.println("请输入学生姓名：");
                    String addName = sc.next();
                    System.out.println("请输入学生年龄：");
                    int addAge = sc.nextInt();
                    System.out.println("请输入学生班级：");
                    String addClass = sc.next();
                    students.add(new student(addId, addName, addAge, addClass));
                    System.out.println("添加学生成功");
                    break;
                case 4:
                    System.out.println("您选择了查询学生");
                    System.out.println("请输入要查询的学生id：");
                    String queryId = sc.next();
                    student query = findById(students, queryId);
                    if (query == null) {
                        System.out.println("没有这个学生");
                    } else {
                        System.out.println("这个学生的信息是：" + query);
                    }
                    break;
                case 2:
                    System.out.println("您选择了删除学生");
                    System.out.println("请输入要删除的学生id：");
                    String delId = sc.next();
                    student del = findById(students, delId);
                    if (del == null) {
                        System.out.println("没有这个学生");
                    } else {
                        students.remove(del);
                        System.out.println("删除学生成功");
                    }
                    break;
                case 3:
                    System.out.println("您选择了修改学生信息");
                    System.out.println("请输入要修改的学生id：");
                    String updateId = sc.next();
                    student update = findById(students, updateId);
                    if (update == null) {
                        System.out.println("没有这个学生");
                        break;
                    }
                    System.out.println("请输入新的姓名：");
                    update.setName(sc.next());
                    System.out.println("请输入新的年龄：");
                    update.setAge(sc.nextInt());
                    System.out.println("请输入新的班级：");
                    update.setClassName(sc.next());
                    System.out.println("修改学生信息成功");
                    break;
                case 5:
                    System.out.println("您选择了退出");
                    System.out.println("谢谢使用");
                    sc.close();
                    System.out.println("程序结束");
                    System.exit(0);//退出程序
                    break;
                case 6:
                    System.out.println("您选择了展示全部学生");
                    for (student s : students) {
                        System.out.println(s);
                    }
                    break;
                default:
                    System.out.println("您输入的功能选择有误，请重新输入");
                    break;
            }
        }
    }
    //按学号查找学生，找到返回该学生，找不到返回 null
    private static student findById(ArrayList<student> students, String id) {
        for (student s : students) {
            if (s.getId().equals(id)) {//字符串比较要用 equals，不能用 ==
                return s;
            }
        }
        return null;
    }
}