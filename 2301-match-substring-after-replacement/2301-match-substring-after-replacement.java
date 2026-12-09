class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> replacementMap = new HashMap<>();
        for (char[] mapping : mappings) {
            char originalChar = mapping[0];
            char replacementChar = mapping[1];
            replacementMap.computeIfAbsent(originalChar, key -> new HashSet<>())
                         .add(replacementChar);
        }
        int mainStringLength = s.length();
        int subStringLength = sub.length();
        for (int startIndex = 0; startIndex <= mainStringLength - subStringLength; startIndex++) {
            boolean isMatch = true;
            for (int subIndex = 0; subIndex < subStringLength && isMatch; subIndex++) {
                char mainChar = s.charAt(startIndex + subIndex);
                char subChar = sub.charAt(subIndex);              
                boolean charactersMatch = (mainChar == subChar);
                boolean isValidReplacement = replacementMap.getOrDefault(subChar, Collections.emptySet())
                                                           .contains(mainChar);
              
                if (!charactersMatch && !isValidReplacement) {
                    isMatch = false;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        return false;
    }
}