package com.example.niwakimaster;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "pine_trees"){
    public class PineTrees{
        @PrimaryKey(autoGenerate = true)
        public  int id; //row num age comm
        public String name;
        public String row;
        public String number;
        public String age;
        public String comment;

        public PineTrees( String name, String row, String number, String age, String comment){
            this.name = name;
            this.row = row;
            this.age = age;
            this.number = number;
            this.comment = comment;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getRow() { return row; }
        public void setRow(String row) { this.row = row; }
        public String getNumber() { return number; }
        public void setNumber(String number) { this.number = number; }
        public String getAge() { return age; }
        public void setAge(String age) { this.name = age; }
        public String getComment() { return comment; }
        public void setComment(String comment) { this.comment = comment; }

    }
}