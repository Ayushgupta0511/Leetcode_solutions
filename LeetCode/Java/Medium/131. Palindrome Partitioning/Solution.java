class Solution {
    public List<List<String>> partition(String s) {
        List<String> list = new ArrayList<>();
        List<List<String>> parent = new ArrayList<>();
        substring(0,s,list,parent);
        return parent;
    }
    void substring(int index,String s , List<String> list, List<List<String>> parent){
        String ans ="";
        if(index == s.length()){
            parent.add(new ArrayList<>(list));
            return;
        }
        for(int j=index;j < s.length();j++){
            ans = s.substring(index, j+1);
            if(ans.equals(new StringBuilder(ans).reverse().toString())){
                list.add(ans);
                substring(j+1,s,list,parent);
                list.remove(list.size()-1);
             }
        }
    //     for(int j=index;j < s.length();j++){
    //         if(ispalindrome(s,index,j)){
    //             list.add(s.substring(index,j+1));
    //             substring(j+1,s,list,parent);
    //             list.remove(list.size()-1);
    //          }
    //     }
    // }
    // boolean ispalindrome(String s,int start,int end){
    //     while(start <= end){
    //         if(s.charAt(start++) != s.charAt(end--)){
    //             return false;
    //         }
    //     }
        // return true;
    }
}