//导包
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //功能 1增 2查 3删 4改 5筛选 6撤销 7全看 8退出
        ArrayList<student> students = studentdata.init();//拿初始数据
        Scanner sc = new Scanner(System.in);
        student lastDeleted = null;//cun xia zui jin shan diao de na ge
        while (true) {
            System.out.println("学生管理系统");
            System.out.println("1.添加学生");
            System.out.println("2.查询学生");
            System.out.println("3.删除学生");
            System.out.println("4.修改学生信息");
            System.out.println("5.条件筛选");
            System.out.println("6.撤销删除");
            System.out.println("7.展示全部学生");
            System.out.println("8.退出系统");
            System.out.println("请输入您的选择：");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("您选择了新增学生");
                    System.out.println("请输入要新增的学生id：");
                    String addId = sc.next();
                    //先看看id在不在，在就不能加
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
                case 2:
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
                case 3:
                    System.out.println("您选择了删除学生");
                    System.out.println("请输入要删除的学生id：");
                    String delId = sc.next();
                    student del = findById(students, delId);
                    if (del == null) {
                        System.out.println("没有这个学生");
                    } else {
                        students.remove(del);
                        lastDeleted = del;//先留着，等下可能要恢复
                        System.out.println("删除学生成功");
                    }
                    break;
                case 4:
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
                    System.out.println("您选择了条件筛选");
                    System.out.println("1.按班级筛选");
                    System.out.println("2.按年龄范围筛选");
                    int f = sc.nextInt();
                    int found = 0;//ji shu
                    if (f == 1) {
                        System.out.println("请输入班级：");
                        String fClass = sc.next();
                        for (student s : students) {
                            if (s.getClassName().equals(fClass)) {
                                System.out.println(s);
                                found++;
                            }
                        }
                    } else if (f == 2) {
                        System.out.println("请输入最小年龄：");
                        int minAge = sc.nextInt();
                        System.out.println("请输入最大年龄：");
                        int maxAge = sc.nextInt();
                        for (student s : students) {
                            if (s.getAge() >= minAge && s.getAge() <= maxAge) {
                                System.out.println(s);
                                found++;
                            }
                        }
                    } else {
                        System.out.println("输入有误，请重新输入");
                        break;
                    }
                    if (found == 0) {
                        System.out.println("没有找到符合条件的学生");
                    }
                    break;
                case 6:
                    System.out.println("您选择了撤销删除");
                    if (lastDeleted == null) {
                        System.out.println("本次运行还没有删除过学生，没有可以恢复的记录");
                        break;
                    }
                    //恢复前先看学号是否被占，不能有重复学号
                    if (findById(students, lastDeleted.getId()) != null) {
                        System.out.println("这个学号已经存在，不能恢复");
                        lastDeleted = null;
                        break;
                    }
                    students.add(lastDeleted);
                    System.out.println("恢复学生成功：" + lastDeleted);
                    lastDeleted = null;//qing diao, bu nenghui fu liang ci
                    break;
                case 7:
                    System.out.println("您选择了展示全部学生");
                    for (student s : students) {
                        System.out.println(s);
                    }
                    break;
                case 8:
                    System.out.println("您选择了退出");
                    System.out.println("谢谢使用");
                    sc.close();
                    System.out.println("程序结束");
                    System.exit(0);
                    break;
                default:
                    System.out.println("您输入的功能选择有误，请重新输入");
                    break;
            }
        }
    }
    //找人用的
    private static student findById(ArrayList<student> students, String id) {
        for (student s : students) {
            if (s.getId().equals(id)) {//别用==，字符串得用equals
                return s;
            }
        }
        return null;
    }
}
