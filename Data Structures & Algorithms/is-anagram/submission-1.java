class Solution {
    public boolean isAnagram(String s, String t) {
    //    HashMap<Character,Integer>map=new HashMap<>();
    //    for(char ch:s.toCharArray()){
    //       if(map.containsKey(ch)){
    //         map.put(ch,map.get(ch)+1);
    //       }else{
    //         map.put(ch,1);
    //       }
    //    }
    //    for(char ch:t.toCharArray()){
    //     if(!map.containsKey(ch)){
    //         return false;
    //     }
    //     map.put(ch,map.get(ch)-1);
    //     if(map.get(ch)==0){
    //         map.remove(ch);
    //     }
    //    }
    //    return map.isEmpty();

    //method-2


    char[] s1=s.toCharArray();
    char[] s2=t.toCharArray();
    Arrays.sort(s1);
    Arrays.sort(s2);
    String ist=new String(s1);
    String snd=new String(s2);

    return ist.equals(snd);
    }
}