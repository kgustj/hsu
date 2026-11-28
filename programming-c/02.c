#define _CRT_SECURE_NO_WARNINGS
#include <stdio.h>

void q1_1() {
    printf("이름: 홍길동\n");
    printf("나이: 20살\n");
    printf("주소: 서울 OO구\n");
    printf("\n");
}

void q1_2() {
    printf("Hello\nC\nProgrammers!\n");
    printf("\n");
}

void q1_3() {
    printf("------------------------------\n");
    printf("\t학과: OO학부\n");
    printf("\t학번: 0000000\n");
    printf("\t성명: 홍길동\n");
    printf("------------------------------\n");
    printf("\n");
}

void q1_4() {
    printf("일\t월\t화\t수\t목\t금\t토\n");
    printf("1\t2\t3\t4\t5\t6\t7\n");
    printf("8\t9\t10\t11\t12\t13\t14\n");
    printf("15\t16\t17\t18\t19\t20\t21\n");
    printf("22\t23\t24\t25\t26\t27\t28\n");
    printf("29\t30\t31\n");
    printf("\n");
}

void q1_5() {
    printf("7+8 = %d\n", 7 + 8);
    printf("7-8 = %d\n", 7 - 8);
    printf("7*8 = %d\n", 7 * 8);
    printf("7/8 = %d\n", 7 / 8);
}

void q2_1() {
    float salary, time; // 변수 지정
    printf("연봉을 입력하시오(단위: 만원): ");
    scanf("%f", &salary); // float형으로 입력
    time = 1000000000 / (salary * 10000); // 연산
    printf("10억을 모으는데 걸리는 시간(단위: 년): %.2f\n", time);
    printf("\n");
}

void q2_2() {
    float mile, meter; // 변수 지정
    printf("마일을 입력하시오: ");
    scanf("%f", &mile); // float형으로 입력
    meter = mile * 1609; // 연산
    printf("%.1f 마일은 %.2f미터입니다.\n", mile, meter);
    printf("\n");
}

void q2_3() {
    float base, height, area; // 변수 지정
    printf("삼각형의 밑변: ");
    scanf("%f", &base); // float형으로 입력
    printf("삼각형의 높이: ");
    scanf("%f", &height); // float형으로 입력
    area = 0.5 * base * height; // 연산
    printf("삼각형의 넓이: %.2f\n", area);
    printf("\n");
}

void q2_4() {
    float f, c; // 변수 지정
    printf("화씨값을 입력하시오: ");
    scanf("%f", &f); // float형으로 입력
    c = (5.0 / 9.0) * (f - 32.0); // 연산
    printf("섭씨값은 %.2f도 입니다.\n", c);
    printf("\n");
}

void q2_5() {
    float x, result; // 변수 지정
    printf("실수를 입력하시오: ");
    scanf("%f", &x); // float형으로 입력
    result = 3 * x * x + 7 * x + 11; // 연산
    printf("다항식의 값은: %.2f\n", result);
    printf("\n");
}

void q2_6() {
    double earth, moon; // 변수 지정
    printf("몸무게를 입력하시오(단위: kg): ");
    scanf("%lf", &earth); // double형으로 입력
    moon = earth * 0.17; // 연산
    printf("달에서의 몸무게는 %.2lfkg입니다.\n", moon);
}

int main(void) {
    // q1_1();
    // q1_2();
    // q1_3();
    // q1_4();
    // q1_5();
    // q2_1();
    // q2_2();
    // q2_3();
    // q2_4();
    // q2_5();
    q2_6();
    return 0;
}
