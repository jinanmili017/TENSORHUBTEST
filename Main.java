//引入字典和输出的头文件
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //有十个功能 分别是 1.添加学生 2.查询学生 3.删除学生 4.修改学生信息 5.条件筛选 6.排序展示 7.简单统计 8.撤销删除 9.展示全部学生 10.退出系统
        //先要建立一个字典 这个arraylist用来存学生
        ArrayList<student> students = studentdata.init();//从 studentdata 里把准备好的学生拿过来
        Scanner sc = new Scanner(System.in);//创建一个扫描器对象 用来接收用户输入
        student lastDeleted = null;//记下本次运行中最近一次删掉的学生，用来撤销删除
        while (true) {
            System.out.println("学生管理系统");
            System.out.println("1.添加学生");
            System.out.println("2.查询学生");
            System.out.println("3.删除学生");
            System.out.println("4.修改学生信息");
            System.out.println("5.条件筛选");
            System.out.println("6.排序展示");
            System.out.println("7.简单统计");
            System.out.println("8.撤销删除");
            System.out.println("9.展示全部学生");
            System.out.println("10.退出系统");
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
                        lastDeleted = del;//把删掉的学生留下，等下可能要恢复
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
                    int found = 0;//数一下找到了几个学生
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
                    System.out.println("您选择了排序展示");
                    System.out.println("1.按学号排序");
                    System.out.println("2.按姓名排序");
                    System.out.println("3.按年龄排序");
                    int sortBy = sc.nextInt();
                    System.out.println("1.升序");
                    System.out.println("2.降序");
                    int order = sc.nextInt();
                    if (sortBy != 1 && sortBy != 2 && sortBy != 3) {
                        System.out.println("排序依据输入有误，请重新输入");
                        break;
                    }
                    //冒泡排序，两两比较，顺序不对就换位置
                    for (int i = 0; i < students.size() - 1; i++) {
                        for (int j = 0; j < students.size() - 1 - i; j++) {
                            student a = students.get(j);
                            student b = students.get(j + 1);
                            int cmp = 0;
                            if (sortBy == 1) {
                                cmp = a.getId().compareTo(b.getId());
                            } else if (sortBy == 2) {
                                cmp = a.getName().compareTo(b.getName());
                            } else {
                                cmp = a.getAge() - b.getAge();
                            }
                            if (order == 2) {
                                cmp = -cmp;//降序就是把比较结果反过来
                            }
                            if (cmp > 0) {
                                student t = a;
                                students.set(j, b);
                                students.set(j + 1, t);
                            }
                        }
                    }
                    for (student s : students) {
                        System.out.println(s);
                    }
                    break;
                case 7:
                    System.out.println("您选择了简单统计");
                    System.out.println("学生总人数：" + students.size());
                    if (students.size() == 0) {
                        System.out.println("暂时没有学生，没法统计");
                        break;
                    }
                    //先看看一共有哪几个班
                    ArrayList<String> classes = new ArrayList<String>();
                    for (student s : students) {
                        int had = 0;
                        for (String c : classes) {
                            if (c.equals(s.getClassName())) {
                                had = 1;
                                break;
                            }
                        }
                        if (had == 0) {
                            classes.add(s.getClassName());
                        }
                    }
                    //再数每个班各有多少人
                    for (String c : classes) {
                        int num = 0;
                        for (student s : students) {
                            if (s.getClassName().equals(c)) {
                                num++;
                            }
                        }
                        System.out.println(c + "：" + num + "人");
                    }
                    int sum = 0;
                    for (student s : students) {
                        sum += s.getAge();
                    }
                    double avg = 1.0 * sum / students.size();//乘个1.0，不然小数会被砍掉
                    System.out.println("平均年龄：" + avg);
                    break;
                case 8:
                    System.out.println("您选择了撤销删除");
                    if (lastDeleted == null) {
                        System.out.println("本次运行还没有删除过学生，没有可以恢复的记录");
                        break;
                    }
                    //恢复之前先看看学号有没有被占掉，不能弄出两个一样的学号
                    if (findById(students, lastDeleted.getId()) != null) {
                        System.out.println("这个学号已经存在，不能恢复");
                        lastDeleted = null;
                        break;
                    }
                    students.add(lastDeleted);
                    System.out.println("恢复学生成功：" + lastDeleted);
                    lastDeleted = null;//恢复完就清掉，不能一直恢复同一个人
                    break;
                case 9:
                    System.out.println("您选择了展示全部学生");
                    for (student s : students) {
                        System.out.println(s);
                    }
                    break;
                case 10:
                    System.out.println("您选择了退出");
                    System.out.println("谢谢使用");
                    sc.close();
                    System.out.println("程序结束");
                    System.exit(0);//退出程序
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