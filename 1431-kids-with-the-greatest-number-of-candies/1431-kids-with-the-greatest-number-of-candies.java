class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int sum = 0;
        for(int candy:candies){
            if(candy>sum){
                sum = candy;
            }
        }
        List<Boolean> result = new ArrayList<>(candies.length);

        for(int candy : candies){
            result.add(candy+extraCandies>=sum);
        }
        return result;
    }
}