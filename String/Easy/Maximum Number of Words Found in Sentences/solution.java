class Solution {
    public int mostWordsFound(String[] sentences) {
       int l=0;
        for(int i=0;i<sentences.length;i++)
        {
            String str=sentences[i];
            int flag=0;
            for(int j=0;j<str.length();j++){
                char ch=str.charAt(j);
                if(ch==' ')
                flag++;
            }
            flag=flag+1;
            if (l<flag)
              l=flag;
        }
        return l;
    }
}