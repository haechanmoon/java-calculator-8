package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        char[] delimiters = new char[3];
        delimiters[0] = ',';
        delimiters[1] = ':';

        if (input.startsWith("//") && input.contains("\n")) {
            delimiters[2] = input.charAt(2);
        }


    }
}