#define _CRT_SECURE_NO_WARNINGS
#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <unistd.h>

void q1() {
    int count;
    printf("카운터의 초기값을 입력하시오(단위: 초): ");
    scanf("%d", &count);
    for (; count > 0; count--) {
        printf("%d ", count);
        sleep(1);
    }
    printf("\n\a");
    printf("\n");
}

void q2() {
    int sum2 = 0;
    for (int i = 1; i <= 100; i++) {
        if ((i % 3) == 0) {
            sum2 += i;
        }
    }
    printf("1부터 100까지 모든 3의 배수의 합은 %d입니다.\n", sum2);
    printf("\n");
}

void q3() {
    int sum3 = 0, x3 = 0;
    for (int i = 0; i < 3; i++) {
        printf("숫자를 입력하시오: ");
        scanf("%d", &x3);
        if (x3 >= 0) {
            sum3 += x3;
        } else {
            i--;
        }
    }
    printf("합계는 %d입니다.\n", sum3);
    printf("\n");
}

void q4() {
    int x4;
    printf("정수를 입력하시오: ");
    scanf("%d", &x4);
    printf("약수: ");
    for (int i = 1; i <= x4; i++) {
        if (x4 % i == 0) {
            printf("%d ", i);
        }
    }
    printf("\n");
    printf("\n");
}

void q5() {
    double x5, output, power;
    printf("실수의 값을 입력하시오: ");
    scanf("%lf", &x5);
    printf("거듭제곱 횟수를 입력하시오: ");
    scanf("%lf", &power);
    output = 1;
    for (int i = 0; i < power; i++) {
        output *= x5;
    }
    printf("결과값은 %.2lf\n", output);
    printf("\n");
}

void q6() {
    int x6, res6 = 0;
    printf("n의 값을 입력하시오: ");
    scanf("%d", &x6);
    for (int i = 1; i <= x6; i++) {
        res6 += i * i;
    }
    printf("결과값은 %d입니다.\n", res6);
    printf("\n");
}

void q7() {
    int x7;
    printf("정수를 입력하시오: ");
    scanf("%d", &x7);
    for (int y = 1; y <= x7; y++) {
        for (int x = 0; x < (x7 - y); x++) {
            printf(" ");
        }
        for (int x = 0; x < y; x++) {
            printf("*");
        }
        printf("\n");
    }
    printf("\n");
}

void q8() {
    int x8;
    printf("정수를 입력하시오: ");
    scanf("%d", &x8);
    for (int y = 1; y <= x8; y++) {
        for (int x = 1; x <= y; x++) {
            printf("%d ", x);
        }
        printf("\n");
    }
    printf("\n");
}

void q9() {
    int x91, x92, lcm;
    printf("정수 2개를 입력하시오: ");
    scanf("%d %d", &x91, &x92);
    lcm = (x91 >= x92) ? x91 : x92;
    while (1) {
        if (lcm % x91 == 0 && lcm % x92 == 0) {
            break;
        }
        lcm++;
    }
    printf("최소공배수는 %d입니다.\n", lcm);
    printf("\n");
}

void q10() {
    for (int i = 2; i <= 100; i++) {
        int flag = 1;
        for (int j = 2; j < i; j++) {
            if (i % j == 0) flag = 0;
        }
        if (flag == 1) printf("%d ", i);
    }
    printf("\n");
    printf("\n");
}

void q11() {
    int x11, level = 100;
    while (1) {
        printf("현재 연료량: %d\n", level);
        if (level <= 0) {
            printf("연료가 소진되었습니다.\n");
            break;
        } else if (level < 20) {
            printf("(경고) 연료가 20리터 미만입니다\n");
        }
        printf("연료 충전은 +, 소모는 -로 입력해주세요: ");
        scanf("%d", &x11);
        level += x11;
    }
    printf("\n");
}

void q12() {
    int x12;
    while (1) {
        printf("막대의 높이(종료: -1): ");
        scanf("%d", &x12);
        if (x12 < 0) {
            break;
        }
        for (int i = 0; i < x12; i++) {
            printf("*");
        }
        printf("\n");
    }
    printf("\n");
}

void q13() {
    int sum13 = 0, i = 0;
    while (1) {
        if (sum13 + i < 10000) {
            i++;
            sum13 += i;
        } else {
            printf("1부터 %d까지의 합이 %d입니다.\n", i, sum13);
            break;
        }
    }
    printf("\n");
}

void q14() {
    int x14, a = 0, b = 1, c = 0;
    printf("몇번째 항까지 구할까요? ");
    scanf("%d", &x14);
    for (int i = 0; i <= x14; i++) {
        if (i % 3 == 0) {
            a = (i == 0) ? 0 : b + c;
            printf("%d, ", a);
        } else if (i % 3 == 1) {
            b = (i == 1) ? 1 : c + a;
            printf("%d, ", b);
        } else if (i % 3 == 2) {
            c = a + b;
            printf("%d, ", c);
        }
    }
    printf("\n");
    printf("\n");
}

void q15() {
    int n, r, res15 = 1;
    printf("n의 값: ");
    scanf("%d", &n);
    printf("r의 값: ");
    scanf("%d", &r);
    for (int i = n; (n - r + 1) <= i; i--) {
        res15 *= i;
    }
    printf("순열의 값은 %d입니다.\n", res15);
    printf("\n");
}

void q16() {
    int x16;
    printf("정수를 입력하시오: ");
    scanf("%d", &x16);
    do {
        printf("%d", x16 % 10);
        x16 /= 10;
    } while (x16 != 0);
    printf("\n");
    printf("\n");
}

void q17() {
    char op;
    int n171, n172;
    printf("*****************\n");
    printf("A---- Add\n");
    printf("S---- Subtract\n");
    printf("M---- Multiply\n");
    printf("D---- Divide\n");
    printf("Q---- Quit\n");
    printf("*****************\n");
    while (1) {
        printf("연산을 선택하시오: ");
        scanf(" %c", &op);
        if (op == 'A' || op == 'a') {
            printf("두 수를 공백으로 분리하여 입력하시오: ");
            scanf("%d %d", &n171, &n172);
            printf("%d\n", n171 + n172);
        } else if (op == 'S' || op == 's') {
            printf("두 수를 공백으로 분리하여 입력하시오: ");
            scanf("%d %d", &n171, &n172);
            printf("%d\n", n171 - n172);
        } else if (op == 'M' || op == 'm') {
            printf("두 수를 공백으로 분리하여 입력하시오: ");
            scanf("%d %d", &n171, &n172);
            printf("%d\n", n171 * n172);
        } else if (op == 'D' || op == 'd') {
            printf("두 수를 공백으로 분리하여 입력하시오: ");
            scanf("%d %d", &n171, &n172);
            printf("%d\n", n171 / n172);
        } else if (op == 'Q' || op == 'q') {
            break;
        }
    }
    printf("\n");
}

void q21() {
    int min = 0, max = 100, track, x21;
    printf("컴퓨터가 당신이 생각하는 숫자를 알아맞히는 게임입니다.\n");
    printf("%d과 %d사이 하나의 숫자를 생각하세요.\n", min, max);
    printf("컴퓨터가 제시한 숫자보다 높으면 1, 낮으면 -1이라고 하세요.\n");
    printf("컴퓨터가 숫자를 맞히면 0이라고 하세요.\n");
    while (1) {
        track = (min + max) / 2;
        printf("숫자가 %d 인가요? ", track);
        scanf("%d", &x21);
        if (x21 == 1) min = track;
        else if (x21 == -1) max = track;
        else if (x21 == 0) break;
    }
    printf("\n");
}

void off1() {
    int x;
    for (x = 0; x < 10; x++) {
        if (x > 5) continue;
        if (x > 8) break;
        printf("Hello World!\n");
    }
}

void off2() {
    int i = 0;
    while (i < 10) {
        printf("%d\n", i);
        i += 3;
    }
}

void off3() {
    int x, y;
    for (x = 0; x < 3; x++) {
        for (y = 2; y >= 0; y--) {
            printf("*");
        }
        printf("\n");
    }
}

void off4() {
    int i = 0;
    while (i < 10) {
        printf("%d의 값\n", i);
        i++;
    }
}

void off5() {
    char x;
    int y;
    printf("기호입력");
    scanf("%c", &x);
    printf("기호몇개");
    scanf("%d", &y);
    for (int z = 0; z < y; z++) {
        printf("%c", x);
    }
    printf("\n");
}

void off6() {
    int x, y = 0;
    printf("정수입력");
    scanf("%d", &x);
    while (x != 0) {
        y += (x % 10);
        x /= 10;
    }
    printf("%d\n", y);
}

void off7() {
    int x;
    printf("양수입력");
    scanf("%d", &x);
    if (x % 5 == 0) {
        printf("5의 배수가 입력되었습니다.\n");
    }
}

void off8() {
    int i, result = 0;
    for (i = 1; i <= 100; i++) {
        if ((i % 5) == 0 || (i % 8) == 0) {
            result += i;
        }
    }
    printf("5와 8의 배수의 합계는 %d\n", result);
    printf("\n");
}

void off9() {
    int rand1, rand2, input;
    srand(time(NULL));
    rand1 = rand() % 100;
    rand2 = rand() % 100;
    printf("%d + %d = ", rand1, rand2);
    scanf("%d", &input);
    if (input == (rand1 + rand2)) {
        printf("맞았습니다.\n");
    } else {
        printf("틀렸습니다.\n");
    }
}

int main(void) {
    // q1();
    // q2();
    // q3();
    // q4();
    // q5();
    // q6();
    // q7();
    // q8();
    // q9();
    // q10();
    // q11();
    // q12();
    // q13();
    // q14();
    // q15();
    // q16();
    // q17();
    // q21();
    // off1();
    // off2();
    // off3();
    // off4();
    // off5();
    // off6();
    // off7();
    // off8();
    off9();
    return 0;
}
