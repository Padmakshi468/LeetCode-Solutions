class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> hm = new HashMap<>();
        StringBuilder sb = new StringBuilder("");

        if(s.length()<t.length())
        return new String("");

        for(int i=0;i<t.length();i++){
            hm.put(t.charAt(i), hm.getOrDefault(t.charAt(i),0)+1);
        }
        int l=0;
        int m=t.length();
        int ind=0;
        int len=Integer.MAX_VALUE;
        for(int r=0;r<s.length();r++){
            char ch = s.charAt(r);
            if(hm.containsKey(ch)){
                if(hm.get(ch)>0)
                   {
                    m--;}
                hm.put(ch,hm.get(ch)-1);

            }
            //shrink

            while(m==0){
                //update len
                if((r-l+1)<len)
                   {ind=l;
                     len=(r-l+1);}

                if(hm.containsKey(s.charAt(l)))
                   { hm.put( s.charAt(l), hm.get(s.charAt(l)) +1);
                if(hm.get(s.charAt(l))>0)
                { m++;}
                }

                l++;

            }
        }
        if(len!=Integer.MAX_VALUE){
            for(int i=ind;i<(ind+len);i++){
                sb.append(s.charAt(i));
            }
        }
        else
        return new String("");

        return sb.toString();
    }
}