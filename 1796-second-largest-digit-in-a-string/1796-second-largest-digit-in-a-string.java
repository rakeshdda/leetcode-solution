class Solution {
    public int secondHighest(String s) {
        
        int largest=-1;
        int sLargest =-1;

        for(int i=0; i< s.length(); i++){


            if(Character.isDigit(s.charAt(i))){

                if(s.charAt(i)-'0' > largest){
                    sLargest =largest;
                    largest = s.charAt(i)-'0';        
                }else if(s.charAt(i)-'0' == largest){
                    continue;
                }
                else if(s.charAt(i)-'0' > sLargest){
                    sLargest = s.charAt(i)-'0';  
                }
            }
        }
        return sLargest;
    }
}