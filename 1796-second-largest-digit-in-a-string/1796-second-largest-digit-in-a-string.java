class Solution {
    public int secondHighest(String s) {

        int firstnum=-1,secondnum=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c >= '0' && c <='9'){
                int digit = c-'0';

                if(digit > firstnum){
                    secondnum = firstnum;
                    firstnum = digit;
                }
                else if(digit > secondnum && digit < firstnum) {
                secondnum = digit;
            }
        }
    }
        return secondnum;
    }
}