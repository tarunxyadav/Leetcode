
import java.util.*;

class ProductOfNumbers {
    ArrayList<Integer> nums;

    public ProductOfNumbers() {
        nums = new ArrayList<>();
    }

    public void add(int num) {
        nums.add(num);
    }

    public int getProduct(int k) {
        int product = 1;
        int n = nums.size();

        for (int i = n - 1; i >= n - k; i--) {
            if (nums.get(i) == 0) {
                return 0;
            }
            product *= nums.get(i);
        }

        return product;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */