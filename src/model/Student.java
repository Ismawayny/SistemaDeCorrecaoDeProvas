package model;

public class Student {

    private String name;
    private Long id;
    private Integer processNumber;
    private Integer orderNumber;
    private ClassGroup classGroup;


    public Student(String name,Integer processNumber, Integer orderNumber) {
        this.name = name;
        this.processNumber = processNumber;
        this.orderNumber = orderNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getProcessNumber() {
        return processNumber;
    }

    public void setProcessNumber(Integer processNumber) {
        this.processNumber = processNumber;
    }

    public Integer getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Integer orderNumber) {
        this.orderNumber = orderNumber;
    }

    public ClassGroup getClassGroup() {
        return classGroup;
    }
    public void setClassGroup(ClassGroup classGroup) {
        this.classGroup = classGroup;
    }

}