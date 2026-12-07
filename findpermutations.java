class findpermutations{
    public static void findpermutations(String str , String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recursion 
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            String NEWstr=str.substring(0,i)+str.substring(i+1);
            findpermutations(NEWstr,ans+ch);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        findpermutations(str, "");
    }

}