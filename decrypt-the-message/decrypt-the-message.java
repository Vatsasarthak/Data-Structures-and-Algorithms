}
            }

            String word = token.substring(0, index);
            int key = Integer.parseInt(token.substring(index + 1));
            int shift = key % 26;
            for(int j = 0; j < word.length(); j++){
                char c = word.charAt(j);
                char newC = (char) (c - shift);
               
                if(newC < 'a'){
                    newC += 26;
                }
                sb.append(newC);
            }
            if(i < tokens.length - 1){
                sb.append(" ");
            }
        }
        return sb.toString();
    }
            String token = tokens[i];
            int index = -1;
            for(int j = 0; j < token.length(); j++){
                if(token.charAt(j) == '#'){
                    index = j;
                    break;
        for(int i = 0; i < tokens.length; i++){
        StringBuilder sb = new StringBuilder();
        String[] tokens = s.split(" ");
    public String decryptMessage(String s) {
class Solution {