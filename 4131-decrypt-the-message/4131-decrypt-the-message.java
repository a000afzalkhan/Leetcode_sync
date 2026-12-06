class Solution {
    public String decryptMessage(String s) {
        String[] words = s.split("\\s+");
        StringBuilder r = new StringBuilder();

        for (String word : words) {
            if (r.length() > 0) r.append(" ");

            int sharp = word.indexOf('#');
            int x = Integer.parseInt(word.substring(sharp + 1)) % 26;

            word = word.substring(0, sharp);

            StringBuilder temp = new StringBuilder();
            for (char c : word.toCharArray()) {
                int v = c - 'a' - x;
                if (v < 0) v += 26;
                temp.append((char) ('a' + v));
            }

            r.append(temp);
        }

        return r.toString();
    }
}