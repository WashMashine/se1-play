package numbers;

import java.util.*;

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
    public Set<Set<Integer>> findAllSums(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }

        Set<Set<Integer>> results = new HashSet<>();
        if (numbers.length == 0) return results;

        // 1) sort array
        int[] a = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(a);

        // 2) backtracking search for combinations summing to target
        int n = a.length;
        int[] index = new int[n];       // index[depth] = index chosen at that depth
        int depth = -1;               // -1 means empty current path
        int start = 0;                // next index to try at current depth
        int currSum = 0;              // sum of current path
        List<Integer> combo = new ArrayList<>();

        while (true) {
            boolean descended = false;

            // try extending current combo
            for (int i = start; i < n; i++) {
                // skip duplicates at the same depth
                if (i > start && a[i] == a[i - 1]) continue;

                int next = a[i];

                // prune: since a[] is sorted, anything beyond i would be >= next
                if (currSum + next > target) break;

                // choose a[i]
                depth++;
                index[depth] = i;
                currSum += next;
                combo.add(next);

                if (currSum == target) {
                    // use LinkedHashSet so element order inside each combo is stable (ascending)
                    results.add(new LinkedHashSet<>(combo));

                    // backtrack the last choice immediately and continue trying siblings
                    currSum -= next;
                    combo.remove(combo.size() - 1);
                    depth--;

                    start = i + 1;
                    while (start < n && a[start] == a[start - 1]) start++;
                    // stay at same depth, keep the for-loop running
                } else {
                    // go one level deeper next iteration
                    start = i + 1;
                    descended = true;
                }

                if (descended) break; // break for-loop to dive deeper
            }

            if (descended) continue;

            // no more extensions at this depth -> pop/backtrack
            if (depth < 0) break; // fully done

            int poppedIndex = index[depth];
            int poppedVal = a[poppedIndex];
            currSum -= poppedVal;
            combo.remove(combo.size() - 1);
            depth--;

            // resume at sibling after popped index, skipping duplicates at this depth
            start = poppedIndex + 1;
            while (start < n && a[start] == a[start - 1]) start++;
        }

        return results;
    }

}
