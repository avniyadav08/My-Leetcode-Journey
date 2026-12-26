class Solution {
    public boolean isPalindrome(String s) {
        String str=s.toLowerCase().replaceAll("[^a-z0-9]","");

        String ans="";

        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);

            ans+=ch;
        }

        if(str.equals(ans)){
            return true;
        }

        return false;
    }
}