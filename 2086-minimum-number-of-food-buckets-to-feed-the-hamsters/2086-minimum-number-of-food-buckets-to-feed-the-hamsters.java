
class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            // Agar current position hamster hai
            if (arr[i] == 'H') {

                // Left mein bucket already hai
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Right mein bucket rakh sakte hain
                if (i + 1 < arr.length && arr[i + 1] == '.') {

                    arr[i + 1] = 'B';
                    count++;

                }

                // Left mein bucket rakh sakte hain
                else if (i > 0 && arr[i - 1] == '.') {

                    arr[i - 1] = 'B';
                    count++;

                }

                // Bucket rakhne ki jagah nahi hai
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
