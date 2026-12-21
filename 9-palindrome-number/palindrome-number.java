class Solution {
    public boolean isPalindrome(int x) {
        String inttostr = Integer.toString(x);
        String rever = new StringBuilder(inttostr).reverse().toString();
            return rever.equals(inttostr);
        
    }
}