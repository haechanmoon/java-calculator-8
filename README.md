# 우아한 테크코스 프리코스 1주차

[문자열 덧셈 계산기]

## 구현할 기능 목록

-쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달하는 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
앞의 기본 구분자(쉼표, 콜론) 외에 커스텀 구분자를 지정할 수 있다. 커스텀 구분자는 문자열 앞부분의 "//"와 "\n"
-사이에 위치하는 문자를 커스텀 구분자로 사용한다.
-사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.

1. 입력받기
   -[o] --- Console 이용해 구분자와 숫자 받기 (문자열)
   -[o] --- 한 줄을 통째로 읽어온다.

2. 문제 조건 맞춰 처리
   -[o] --- startsWith, contains이용하여 "//" "\n" 확인
   -[o] --- (startsWith = true && contains true) 이면 char[ ] addDelimiter[2]에 저장
   -[o] --- 커스텀 없으면 , : 만 char[] delimiter[1,2] 저장
   -[o] --- split() 함수를 이용하여 String[] getNumber로 구분된 문자열 넣기
   -[o] --- getNumber 에 있는 문자들을 int[]형태로 number에 저장. (int 형태)
    - [ ] --- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException 발생 어플리케이션 종료
    -[ ] --- 구분자가 2개 이상 연속될때 구분자 안에 있는 숫자는 0으로 처리한다.

    -[ ] --- String[] 에 있는 모든 숫자의 합을 sum이라 한다. (int 형태)
        -[ ] --- 음수가 검출되면 IllegalArgumentException 발생 어플리케이션 종료

3. 결과 출력
    -[ ] --- sum 을 출력한다.
