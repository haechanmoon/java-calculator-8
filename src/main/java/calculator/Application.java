package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if (input.isEmpty()) {
            System.out.print("결과 : 0");
            return;
        }
        String regex;
        regex = "[,:]";
        if (input.startsWith("//") && input.contains("\\n")) {
            String customDelimiter;
            customDelimiter = input.substring(2, input.indexOf("\\n"));
            regex = ",|:|" + Pattern.quote(customDelimiter);
            input = input.substring(input.indexOf("\\n") + 2);
        }
        String[] getNumber = input.split(regex);
        int[] number = new int[getNumber.length];
        for (int i = 0; i < number.length; i++) {
            try {
                int checkNumber;
                if (getNumber[i].isEmpty()) {
                    checkNumber = 0; // 2. 빈 문자열이면 0을 할당
                } else {
                    checkNumber = Integer.parseInt(getNumber[i]); // 3. 아니면 숫자로 변환
                }

                if (checkNumber < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }
                number[i] = checkNumber;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("양의 정수가 아닌 값이 포함되어 있습니다.");
            }
        }
        int sum = 0;
        for (int j = 0; j < number.length; j++) {
            sum += number[j];
        }
        System.out.print("결과 : " + sum);
    }
}