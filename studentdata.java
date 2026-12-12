import java.util.ArrayList;

//这个类专门负责"造数据"：把几个学生装进 ArrayList 里交出去
public class studentdata {
//这样进行一些学生数据的存储从而方便后续的操作
    //static 表示这个方法不用 new 对象就能调用，直接写 studentdata.init()
    //返回值类型是 ArrayList<student>，和 Main 里的 students 是同一个类型
    public static ArrayList<student> init() {
        ArrayList<student> students = new ArrayList<>();
        students.add(new student("1001", "张三", 18, "一班"));
        students.add(new student("1002", "李四", 19, "二班"));
        students.add(new student("1003", "王五", 20, "三班"));
        return students;
    }
}