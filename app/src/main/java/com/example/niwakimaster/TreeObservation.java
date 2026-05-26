package com.example.niwakimaster;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tree_observation"){
    public class TreeObservation{
        @PrimaryKey(autoGenerate = true)
        public  int treeId;
        public String date;
        public String status;
        public String note;

        public TreeObservation(int treeId, String date, String status, String note){
            this.treeId = treeId;
            this.date = date;
            this.status = status;
            this.note = note;
        }

        public int getTreeId() { int treeId;return treeId; }
        public void setTreeIdId(int treeId) { this.treeId = treeId; }
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getNote() { return note; }
        public void setNote(String note) { this.note = note; }


    }
}