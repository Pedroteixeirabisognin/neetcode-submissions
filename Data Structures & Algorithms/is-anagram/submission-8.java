class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character,Integer> contagem = new HashMap<>();

        for(int i = 0; i < s.length();i++){
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            contagem.put(charS, contagem.getOrDefault(charS, 0) + 1);
            contagem.put(charT, contagem.getOrDefault(charT, 0) - 1);
        }
        for (int valor : contagem.values()) {
                if (valor != 0) {
                    return false;
                }
        }
       

        return true;

    }
}
