public class book {
    //现在我们要做一个图书管理系统
    //1.定义一个图书类
    private int id;
    private String name;
    boolean isBorrowed;
    public book(int id, String name, boolean isBorrowed) {
        this.id = id;
        this.name = name;
        this.isBorrowed = isBorrowed;//原来写死成 false，传进来的第三个参数被丢掉了
    }
    public int getId() {return id;}
    public String getName() {return name;}
    public boolean isBorrowed() {return isBorrowed;}
    public void jieshu(){isBorrowed=true;}
    public void back(){isBorrowed=false;}
}
