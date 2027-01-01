class Solution {
    public boolean isHappy(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        boolean happy = false;
        String num = String.valueOf(n);
        int sum = 0;
        while (sum != 1) {
            sum = 0;
            for (int i = 0; i < num.length(); i++) {
                int digit = Character.getNumericValue(num.charAt(i));
                sum = sum + (digit*digit);
            }
            if (list.contains(sum)) {
                return false; // not happy :(
            }
            list.add(sum);
            num = String.valueOf(sum);
        } return true; // happy number :)
    }
}