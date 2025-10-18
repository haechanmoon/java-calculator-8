package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        char customDelimiter;

        if (input.startsWith("//") && input.contains("\n")) {
            customDelimiter = input.charAt(2);
        }
        String[] getNumber = input.split("[,:]");
        int[] number = new int[getNumber.length];
        for(int i =0;i< number.length;i++){
            number[i] = Integer.parseInt(getNumber[i]);
        }

}