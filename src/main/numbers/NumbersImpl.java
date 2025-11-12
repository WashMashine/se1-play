package numbers;

import java.util.List;
import java.util.Set;

final class NumbersImpl implements Numbers {
    private NumbersImpl() {} // private constructor

    // Lazy holder class
    private static final class Holder {
        static final Numbers INSTANCE = new NumbersImpl();
    }

    static Numbers getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public long sum(int[] numbers) {
        if (numbers == null) return 0L;
        long sum = 0L;
        for (int n : numbers) sum += n;
        return sum;
    }

    @Override
    public long sum_positive_even_numbers(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        long sum = 0L;
        for (int n : numbers) {
            if (n >= 0 && n % 2 == 0) {
                sum += n;
            }
        }
        return sum;
    }

    @Override
    public long sum_recursive(int[] numbers, int i) {
        if( numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        if(numbers.length == 0) {
            return 0L;
        }
        if (i < 0 || i >= numbers.length) {
            throw new IllegalArgumentException("illegal argument: index out of bounds");
        }

        long sum = 0;
        for (int j = i; j < numbers.length; j++) {
            sum += numbers[j];
        }
        return sum;
    }

    @Override
    public int findFirst(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                return i;
            }
        }

        // not found
        return -1;
    }

    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }

        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x) {
                return i;
            }
        }

        // not found
        return -1;
    }

    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }

        List<Integer> result = new java.util.ArrayList<>();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                result.add(i);
            }
        }

        return result;
    }

    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }

        int[] sorted = java.util.Arrays.copyOf(numbers, numbers.length);
        java.util.Arrays.sort(sorted);

        Set<Pair> result = new java.util.HashSet<>();

        for (int i = 0; i < sorted.length; i++) {
            for(int j = i + 1; j < sorted.length; j++) {
                if (sorted[i] + sorted[j] == sum) {
                    result.add(new Pair(sorted[i], sorted[j]));
                }
            }
        }

        return result;
    }

    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllSums'");
    }
}
