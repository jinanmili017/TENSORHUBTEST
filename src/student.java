public class student {
    // 学生信息 包含学号 姓名 年龄 班级
    private String id;//学号
    private String name;//姓名
    private int age;//年龄
    private String className;//班级

    public student() {
    }

    public student(String id, String name, int age, String className) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.className = className;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        return "学号：" + id + " 姓名：" + name + " 年龄：" + age + " 班级：" + className;
    }
}