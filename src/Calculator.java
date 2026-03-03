import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Float> resultList = new ArrayList<>();
        while (true) {
            System.out.print("=== 계산기 메뉴 ===\n1. 계산하기\n2. 계산 이력 보기\n3. 이력 지우기\n0. 종료\n선택: ");
            int selectNum = scanner.nextInt();
            switch (selectNum) {
                case 1:
                    resultList.addAll(cal());
                    break;
                case 2:
                    System.out.println("계산 이력" + resultList);
                    break;
                case 3:
                    resultList.clear();
                    System.out.println("계산 이력을 지웁니다." + resultList);
                    break;
                case 0:
                    System.out.println("종료합니다.");
                    return;
            }
        }

    }

    //계산기(계산 이력 리스트 반환)
    public static List<Float> cal() {
        Scanner scanner = new Scanner(System.in);
        //연산자 리스트, 빈 계산 이력 리스트 생성
        List<String> operatorList = List.of("+", "-", "*", "/", "^", "%", "sqrt");
        float result = 0;
        List<Float> resultList = new ArrayList<>();
        //계산기
        System.out.println("=== Java 계산기 ===");
        while (true) {
            try {
                System.out.print("첫 번째 숫자: ");
                float firstNum = scanner.nextInt();
                System.out.print("연산자: ");
                String operator = scanner.next();
                System.out.print("두 번째 숫자: ");
                float secondNum = scanner.nextInt();
                //잘못된 연산자 예외 처리
                operatorException(operator, operatorList);
                switch (operator) {
                    case "+":
                        result = (firstNum + secondNum);
                        resultList.add(result);
                        break;
                    case "-":
                        result = (firstNum - secondNum);
                        resultList.add(result);
                        break;
                    case "/":
                        // 0 나누기 예외 처리
                        if (secondNum == 0) {
                            System.out.println("0으로 나눌 수 없습니다.");
                            continue;
                        } else {
                            result = (firstNum / secondNum);
                            resultList.add(result);
                            break;
                        }
                    case "*":
                        result = (firstNum * secondNum);
                        resultList.add(result);
                        break;
                    case "%":
                        result = (firstNum % secondNum);
                        resultList.add(result);
                        break;
                    case "^":
                        result = (float) Math.pow(firstNum, secondNum);
                        resultList.add(result);
                        break;
                    case "sqrt":
                        result = (float) Math.sqrt(firstNum);
                        resultList.add(result);
                        break;
                }
                System.out.printf("결과: %.1f %s %.1f = %.1f%n", firstNum, operator, secondNum, result);
                System.out.print("계속 계산하시겠습니까? (y/n): ");
                String continueYN = scanner.next();
                if (continueYN.equals("n")) {
                    break;
                }
                System.out.printf("이전 결과(%.1f)를 사용하시겠습니까? (y/n): %n", result);
                //TODOs : 이전 결과 사용해서 연산하는 기능 만들기
            } catch (ArithmeticException e) {
                System.out.println("0으로 나눌 수 없습니다.");
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("연산자를 정확히 입력해주세요." + operatorList);
            }
        }
        System.out.println("계산기를 종료합니다.");
        return resultList;
    }

    public static void operatorException(String operator, List<String> operatorList) throws Exception {
        if (!operatorList.contains(operator)) {
            throw new Exception("잘못된 연산자 입력!");
        }
    }

}
