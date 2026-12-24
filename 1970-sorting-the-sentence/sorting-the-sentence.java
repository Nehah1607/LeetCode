class Solution 
{
    public String sortSentence(String s) 
    {
        String words[] =s.split(" ");
        String res[]=new String[words.length];
        for(int i=0;i<words.length;i++)
        {
            char last_char = words[i].charAt(words[i].length()-1);
            int index_last = Character.getNumericValue(last_char);
            String actualWord =words[i].substring(0,words[i].length()-1);
            res[index_last-1]=actualWord;
        }
        return String.join(" ",res);
    }
}