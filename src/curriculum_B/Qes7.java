package curriculum_B;

import java.util.Scanner;

public class Qes7 {

    /*-------------------------------------------------------------------------------
    《問7-1》
    ［概要］ 成績集計処理
    ［詳細］ 点数入力を受け付け、平均点を算出し結果を表示する
    -------------------------------------------------------------------------------*/
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int studentCount;

        try {
            /*-------------------------------------------------------------------------------
            《問7-2》
            ［概要］ 生徒人数入力判定処理
            ［詳細］ 生徒人数を入力として受け付け、2以上になるまで繰り返す
            -------------------------------------------------------------------------------*/
            while (true) {
                System.out.print("生徒の人数を入力してください（2以上）: ");
                String input = scanner.nextLine();

                try {
                    studentCount = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("数字を入力してください。");
                    continue;
                }

                if (studentCount >= 2) {
                    break;
                }

                System.out.println("2以上の数字を入力してください。");
            }

            String[] subjects = { "英語", "数学", "理科", "社会" };
            int subjectCount = subjects.length;

            int[][] scores = new int[studentCount][subjectCount];

            /*-------------------------------------------------------------------------------
            《問7-3》
            ［概要］ 点数入力受付処理
            ［詳細］ 各生徒の各教科の点数を入力として受け付ける（0〜100のみ許可）
            -------------------------------------------------------------------------------*/
            for (int i = 0; i < studentCount; i++) {
                for (int j = 0; j < subjectCount; j++) {
                    while (true) {
                        System.out.print((i + 1) + "人目の『" + subjects[j] + "』の点数を入力してください : ");
                        String input = scanner.nextLine();

                        int score;
                        try {
                            score = Integer.parseInt(input);
                        } catch (NumberFormatException e) {
                            System.out.println("数字を入力してください。");
                            continue;
                        }

                        if (score < 0 || score > 100) {
                            System.out.println("0〜100の範囲で入力してください。");
                            continue;
                        }

                        scores[i][j] = score;
                        break;
                    }
                }

                if (i == 0) {
                    System.out.println();
                }
            }

            double[] studentAverages = new double[studentCount];

            /*-------------------------------------------------------------------------------
            《問7-4》
            ［概要］ 生徒別平均点算出処理
            ［詳細］ 各生徒の平均点を算出する
            -------------------------------------------------------------------------------*/
            for (int i = 0; i < studentCount; i++) {
                int sum = 0;
                for (int j = 0; j < subjectCount; j++) {
                    sum += scores[i][j];
                }
                studentAverages[i] = (double) sum / subjectCount;
            }

            double[] subjectAverages = new double[subjectCount];

            /*-------------------------------------------------------------------------------
            《問7-5》
            ［概要］ 教科別平均点算出処理
            ［詳細］ 各教科の平均点を算出する
            -------------------------------------------------------------------------------*/
            for (int j = 0; j < subjectCount; j++) {
                int sum = 0;
                for (int i = 0; i < studentCount; i++) {
                    sum += scores[i][j];
                }
                subjectAverages[j] = (double) sum / studentCount;
            }

            /*-------------------------------------------------------------------------------
            《問7-6》
            ［概要］ 全体平均点算出処理
            ［詳細］ 全生徒の平均点から全体平均点を算出する
            -------------------------------------------------------------------------------*/
            double totalSum = 0;
            for (double avg : studentAverages) {
                totalSum += avg;
            }
            double overallAverage = totalSum / studentCount;

            /*-------------------------------------------------------------------------------
            《問7-7》
            ［概要］ 集計結果表示処理
            ［詳細］ 算出した平均点を小数第2位まで表示する
            -------------------------------------------------------------------------------*/
            System.out.println();
            for (int i = 0; i < studentCount; i++) {
                System.out.printf("%d人目の平均点は%.2f点です。%n", (i + 1), studentAverages[i]);
            }

            System.out.println();
            for (int j = 0; j < subjectCount; j++) {
                System.out.printf("%sの平均点は%.2f点です。%n", subjects[j], subjectAverages[j]);
            }

            System.out.printf("全体の平均点は%.2f点です。%n", overallAverage);

        } finally {
            scanner.close();
        }
    }
}
