package org.example;

public class PaypayTest {
    public String paypayCardTest1() {
        String[] arr = {"Daisy", "Rose", "Hyacinth", "Poppy"};
        StringBuilder result = new StringBuilder();

        int maxLength = 0;
        for (String str : arr) {
            if (str.length() > maxLength) {
                maxLength = str.length();
            }
        }

        for (int i = 0; i < maxLength; i++) {
            for (String str : arr) {
                if (i < str.length()) {
                    result.append(str.charAt(i));
                }
            }
        }
        return result.toString();
    }

    public int paypayCardTest2() {
        String s = "xzxzx";
        int n = s.length();
        int count = 0;

        for (int i = 1; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                String a = s.substring(0, i);
                String b = s.substring(i, j);
                String c = s.substring(j);

                if (!a.concat(b).equals(b.concat(c)) && !b.concat(c).equals(c.concat(a)) && !c.concat(a).equals(a.concat(b))) {
                    count++;
                }
            }
        }

        return count;

    }

    public int paypayCardTest3() {

        String commands = "LLARL";
        int normal = 0;
        int confused = 0;
        int sameDirectionCount = 0;

        for (char command : commands.toCharArray()) {
            if (command == 'L') {
                normal = (normal + 3) % 4;
            } else if (command == 'R') {
                normal = (normal + 1) % 4;
            } else if (command == 'A') {
                normal = (normal + 2) % 4;
            }

            if (command == 'L') {
                confused = (confused + 1) % 4;
            } else if (command == 'R') {
                confused = (confused + 3) % 4;
            } else if (command == 'A') {
                confused = (confused + 2) % 4;
            }
            if (normal == confused) {
                sameDirectionCount++;
            }
        }

        return sameDirectionCount;
    }
}