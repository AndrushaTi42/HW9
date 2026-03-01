void main() {
//task 1
    System.out.println("Task №1");

    int[] inputArray1 = {25000, 55000, 30000, 45000, 60000};
    float[] outputArray1 = new float[4];
    int sum = 0;
    int max = inputArray1[0];
    int min = inputArray1[0];
    float middle = 0;
//находим сумму
    for (int i : inputArray1) {
        sum += i;
    }
    outputArray1[0] = sum;
    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));
//находим максимум
    for (int i : inputArray1) {
        if (max < i) {
            max = i;
        }
    }
    outputArray1[1] = max;
    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));
//находим минимум
    for (int i : inputArray1) {
        if (min > i) {
            min = i;
        }
    }
    outputArray1[2] = min;
    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));
//находим середину
    for (int i : inputArray1) {
        middle = middle + (i / inputArray1.length);
    }
    //middle = sum/inputArray1.length; так было бы проще, но в критериях обязательно использование "for each"
    outputArray1[3] = middle;
    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));

//task 2
    System.out.println("Task №2");
    int[] inputArray2 = {50500, 33400, 47800, 66200, 60400};
    float[] outputArray2 = new float[5];
    float tax = 0f;
    int index = 0;
    for (int i : inputArray2) {
        tax = i * 0.13f;
        outputArray2[index] = tax;
        System.out.println(inputArray2[index]);
        System.out.println(outputArray2[index]);
        index++;
    }


//task 3
    System.out.println("Task №3");
    int[] inputArray3 = {4500, 5600, 3200, 7100, 5950};
    boolean[] outputArray3 = new boolean[5];
    boolean biggerBonus = true;
    index = 0;
    for (int bonus : inputArray3) {
        biggerBonus = bonus > 5000;
        if (biggerBonus) {
            outputArray3[index] = biggerBonus;
            System.out.println(inputArray3[index]);
            System.out.println(outputArray3[index]);
        } else {
            outputArray3[index] = biggerBonus;
            System.out.println(inputArray3[index]);
            System.out.println(outputArray3[index]);
        }
        index++;
    }


//task 4
    System.out.println("Task №4");
    int[] inputArray4 = {4500, 5600, 3200, -100, 5950};
    boolean[] outputArray4 = new boolean[5];
    boolean amount = true;
    index = 0;
    for (int money : inputArray4) {
        amount = money >= 0;
        if (amount) {
            outputArray4[index] = amount;
            System.out.println(inputArray4[index]);
            System.out.println(outputArray4[index]);
        } else {
            outputArray4[index] = amount;
            System.out.println(inputArray4[index]);
            System.out.println(outputArray4[index]);
            break;
        }
        index++;
    }


//task 5
    System.out.println("Task №5");
    int[] inputArray5 = {4500, 5600, -3200, -7100, 5950};
    int[] outputArray5 = new int[5];
    int month = 0;
    index = 0;
    for (int earnings : inputArray5) {
        if (earnings > 0) {
            month++;
            outputArray5[index] = month;
            System.out.println(inputArray5[index]);
            System.out.println(outputArray5[index]);
            index++;
        } else {
            System.out.println(inputArray5[index]);
            System.out.println(outputArray5[index]);
            index++;
        }
    }
    //выводим количество рентабельных месяцев
    int profitMakingMonth = outputArray5[index - 1];
    System.out.println("Всего рентабельных месяцев: " + profitMakingMonth);

}
