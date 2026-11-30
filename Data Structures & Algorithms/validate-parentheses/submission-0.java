class Solution {
    public boolean isValid(String s) {
       LinkedList<Character> linkedList = new LinkedList<>();

        for(int i = 0; i < s.length(); i++){

            char c = s.charAt(i);

            if(c == '(' || c == '[' || c == '{'){
                linkedList.push(c);
            }
            else{
                
                if(linkedList.isEmpty()){
                    return false;
                }

                char first = linkedList.pop();

                if (c == ')' && first != '(') {
                    return false;
                }

                if (c == ']' && first != '[') {
                    return false;
                }

                if (c == '}' && first != '{') {
                    return false;
                }

            }

        }

        return linkedList.isEmpty();
    }
}
