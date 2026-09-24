class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < nums.length - 2; i++) {

            // Duplicate a ko skip karo
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int a = nums[i];
            int b = i + 1;
            int c = nums.length - 1;

            while(b < c) {

                int sum = a + nums[b] + nums[c];

                if(sum == 0) {

                    List<Integer> temp = new ArrayList<>();

                    temp.add(a);
                    temp.add(nums[b]);
                    temp.add(nums[c]);

                    ans.add(temp);

                    b++;
                    c--;

                    // Duplicate b ko skip karo
                    while(b < c && nums[b] == nums[b - 1]) {
                        b++;
                    }

                    // Duplicate c ko skip karo
                    while(b < c && nums[c] == nums[c + 1]) {
                        c--;
                    }
                }

                if(sum > 0) {
                    c--;
                }

                if(sum < 0) {
                    b++;
                }
            }
        }

        return ans;
    }
}