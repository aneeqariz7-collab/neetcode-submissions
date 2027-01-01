class Solution {
    public int[] plusOne(int[] digits) {
        ArrayList<Integer> newList = new ArrayList<>(); // appending digits to ArrayList
        for (int i = 0; i < digits.length; i++) {
            newList.add(digits[i]);
        }
        boolean addedOne = false;
        for (int i = newList.size() - 1; i >= 0; i--) {
            if (newList.get(i) < 9 && addedOne == false) {
                newList.set(i, (newList.get(i) + 1)); // if the current digit < 9, add one
                addedOne = true;
            } else if (addedOne == false) {
                newList.set(i, 0); // if the current digit = 9, set it to 0
            }
        } if (addedOne == false) {
            newList.add(0, 1); // if all other digits are 0, the leftmost digit becomes 1
        }
        int[] array = new int[newList.size()];
        for (int i = 0; i < array.length; i++) {
            array[i] = newList.get(i); // appending digits to array
        }
        return array;    
    }
}