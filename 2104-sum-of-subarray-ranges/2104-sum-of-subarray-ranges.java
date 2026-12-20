class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
            int MOD = 1_000_000_007;

            int[] leftsmaller = new int[n];
            int[] leftgreater = new int[n];
            int[] rightsmaller = new int[n];
            int[] rightgreater = new int[n];

            int[] stack = new int[n];
            int[] stack2 = new int[n];
            int top = -1,top2=-1;

            // Previous Smaller Element
            for (int i = 0; i < n; i++) {

                while (top >= 0 &&
                        arr[stack[top]] >= arr[i]) {
                    top--;
                }

                leftsmaller[i] = (top == -1)
                        ? i + 1
                        : i - stack[top];

                stack[++top] = i;
            }
            // Previous greater Element
            for (int i = 0; i < n; i++) {

                while (top2 >= 0 && arr[stack2[top2]] <= arr[i]) {
                    top2--;
                }

                leftgreater[i] = (top2 == -1)
                        ? i + 1
                        : i - stack2[top2];

                stack2[++top2] = i;
            }

            // Next Smaller or Equal Element
            top = -1;

            for (int i = n - 1; i >= 0; i--) {

                while (top >= 0 &&
                        arr[stack[top]] > arr[i]) {
                    top--;
                }

                rightsmaller[i] = (top == -1)
                        ? n - i
                        : stack[top] - i;

                stack[++top] = i;
            }
            top2 = -1;

            for (int i = n - 1; i >= 0; i--) {

                while (top2 >= 0 &&
                        arr[stack2[top2]] < arr[i]) {
                    top2--;
                }

                rightgreater[i] = (top2 == -1)
                        ? n - i
                        : stack2[top2] - i;

                stack2[++top2] = i;
            }

            // Calculate contribution
            long smallestSum = 0;
            long largestSum=0;

            for (int i = 0; i < n; i++) {

                long contribution =
                        (long) arr[i] * leftsmaller[i] * rightsmaller[i];

                smallestSum = (smallestSum + contribution) ;

                contribution = (long) arr[i] * leftgreater[i] * rightgreater[i];
                largestSum = (largestSum + contribution) ;
            }

            return (largestSum-smallestSum);
    }
}