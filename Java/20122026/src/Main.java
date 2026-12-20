import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {8, 3, 12, 1, 6};

        System.out.println("Максимум из трёх: " + maxOfThree(4, 9, 2));
        System.out.println("Минимум из пяти: " + minOfFive(4, 9, 2, 7, 1));
        System.out.println("Среднее массива: " + arithmeticMean(numbers));
        System.out.println("Максимум массива: " + maxInArray(numbers));
        System.out.println("Минимум массива: " + minInArray(numbers));

        sort(numbers);
        System.out.println("Отсортированный массив: " + java.util.Arrays.toString(numbers));
        System.out.println("Индекс числа 6: " + binarySearch(numbers, 6));
    }

    public static <T extends Comparable<? super T>> T maxOfThree(T first, T second, T third) {
        T maximum = Objects.requireNonNull(first, "Параметры не должны быть null");
        if (Objects.requireNonNull(second, "Параметры не должны быть null").compareTo(maximum) > 0) {
            maximum = second;
        }
        if (Objects.requireNonNull(third, "Параметры не должны быть null").compareTo(maximum) > 0) {
            maximum = third;
        }
        return maximum;
    }

    public static <T extends Comparable<? super T>> T minOfFive(T first, T second, T third, T fourth, T fifth) {
        T minimum = Objects.requireNonNull(first, "Параметры не должны быть null");
        if (Objects.requireNonNull(second, "Параметры не должны быть null").compareTo(minimum) < 0) {
            minimum = second;
        }
        if (Objects.requireNonNull(third, "Параметры не должны быть null").compareTo(minimum) < 0) {
            minimum = third;
        }
        if (Objects.requireNonNull(fourth, "Параметры не должны быть null").compareTo(minimum) < 0) {
            minimum = fourth;
        }
        if (Objects.requireNonNull(fifth, "Параметры не должны быть null").compareTo(minimum) < 0) {
            minimum = fifth;
        }
        return minimum;
    }

    public static <T extends Number> double arithmeticMean(T[] array) {
        Objects.requireNonNull(array, "Массив не должен быть null");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        double sum = 0;
        for (T value : array) {
            sum += Objects.requireNonNull(value, "Элементы массива не должны быть null").doubleValue();
        }
        return sum / array.length;
    }

    public static <T extends Comparable<? super T>> T maxInArray(T[] array) {
        Objects.requireNonNull(array, "Массив не должен быть null");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        T maximum = Objects.requireNonNull(array[0], "Элементы массива не должны быть null");
        for (int i = 1; i < array.length; i++) {
            T value = Objects.requireNonNull(array[i], "Элементы массива не должны быть null");
            if (value.compareTo(maximum) > 0) {
                maximum = value;
            }
        }
        return maximum;
    }

    public static <T extends Comparable<? super T>> T minInArray(T[] array) {
        Objects.requireNonNull(array, "Массив не должен быть null");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        T minimum = Objects.requireNonNull(array[0], "Элементы массива не должны быть null");
        for (int i = 1; i < array.length; i++) {
            T value = Objects.requireNonNull(array[i], "Элементы массива не должны быть null");
            if (value.compareTo(minimum) < 0) {
                minimum = value;
            }
        }
        return minimum;
    }

    public static <T extends Comparable<? super T>> void sort(T[] array) {
        Objects.requireNonNull(array, "Массив не должен быть null");
        for (T value : array) {
            Objects.requireNonNull(value, "Элементы массива не должны быть null");
        }

        for (int i = 1; i < array.length; i++) {
            T value = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].compareTo(value) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = value;
        }
    }

    public static <T extends Comparable<? super T>> int binarySearch(T[] sortedArray, T key) {
        Objects.requireNonNull(sortedArray, "Массив не должен быть null");
        Objects.requireNonNull(key, "Искомое значение не должно быть null");

        int left = 0;
        int right = sortedArray.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            T value = Objects.requireNonNull(sortedArray[middle], "Элементы массива не должны быть null");
            int comparison = value.compareTo(key);
            if (comparison == 0) {
                return middle;
            }
            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;
    }
}
