class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(i%2!=0){
                char c=(char)(s.charAt(i-1)+(ch-'0'));
                // System.out.println(i+" "+c);
                sb.append(c);
            }
            else{
                sb.append(ch);
            }
        }
        return new String(sb);
    }
}