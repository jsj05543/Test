package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MemberListProcessor {

    public List<Member> combineAndSortLists(List<Member> list1, List<Member> list2) {
        List<Member> combinedList = new ArrayList<>(list1);
        combinedList.addAll(list2);

        Map<Integer, List<Member>> groupedMap = combinedList.stream()
                .collect(Collectors.groupingBy(member -> member.groupID));


        return groupedMap.values().stream()
              //  .flatMap(List::stream)
                .flatMap(group -> group.stream()
                        .sorted(Comparator.comparingInt((Member m) -> m.memberID)
                                .thenComparingInt(m -> m.seatID)))
                .collect(Collectors.toList());
    }
}
