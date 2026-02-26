package model;

public class Subject {
       private Long id;
       private String name;

        public Subject(String name){
            this.id = id;
            this.name = name;
        }

        public void setName(String name){
            this.name = name;
        }
        public String getName(){
            return name;
        }

    public void setId(Long id){
        this.id = id;
    }
    public Long getId(){
        return id;
    }
}
