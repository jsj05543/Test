package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Member {
    public  int groupID;
    public int memberID;
    public int seatID;
    public String name;

    public Member(int groupID, int memberID, int seatID, String name) {
        this.groupID = groupID;
        this.memberID = memberID;
        this.seatID = seatID;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Member{" +
                "groupID=" + groupID +
                ", memberID=" + memberID +
                ", seatID=" + seatID +
                ", name='" + name + '\'' +
                '}';
    }
}