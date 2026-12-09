import java.util.ArrayList;

//这个类专门负责"造数据"：把几本书装进 ArrayList 里交出去
//这样 Main 里就不用每次手动 add 一堆书了
public class BookData {

    //static 表示这个方法不用 new 对象就能调用，直接写 BookData.init()
    //返回值类型是 ArrayList<book>，和 Main 里的 books 是同一个类型
    public static ArrayList<book> init() {
        ArrayList<book> books = new ArrayList<>();

        //new book(id, 书名, 是否被借走) —— 和 book 类的构造函数一一对应
        books.add(new book(1, "数学分析", false));
        books.add(new book(2, "高等代数", false));
        books.add(new book(3, "解析几何", true));   //故意留一本"已借走"的，方便测试
        books.add(new book(4, "英语综合", false));
        books.add(new book(5, "思想政治", false));

        return books;//把装好的箱子整个交回去
    }
}
