
class Solution {
    public String capitalizeTitle(String title) {
        String[] words = title.toLowerCase().split(" ");
        String ans = "";

        for (String w : words) {
            if (w.length() > 2)
                ans += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
            else
                ans += w + " ";
        }

        return ans.trim();
    }
}
