class Solution {

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        List<List<String>> result = new ArrayList<>();

        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        Map<String, List<String>> parents = new HashMap<>();
        Map<String, Integer> level = new HashMap<>();

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        level.put(beginWord, 0);

        int wordLen = beginWord.length();

        while (!queue.isEmpty()) {

            String word = queue.poll();
            int currLevel = level.get(word);

            char[] arr = word.toCharArray();

            for (int i = 0; i < wordLen; i++) {

                char original = arr[i];

                for (char ch = 'a'; ch <= 'z'; ch++) {

                    if (ch == original) continue;

                    arr[i] = ch;
                    String nextWord = new String(arr);

                    if (!dict.contains(nextWord))
                        continue;

                    if (!level.containsKey(nextWord)) {

                        level.put(nextWord, currLevel + 1);
                        queue.offer(nextWord);

                        parents.putIfAbsent(nextWord, new ArrayList<>());
                        parents.get(nextWord).add(word);

                    } else if (level.get(nextWord) == currLevel + 1) {

                        parents.get(nextWord).add(word);
                    }
                }

                arr[i] = original;
            }
        }

        if (!level.containsKey(endWord))
            return result;

        List<String> path = new ArrayList<>();
        dfs(endWord, beginWord, parents, path, result);

        return result;
    }

    private void dfs(String word,
                     String beginWord,
                     Map<String, List<String>> parents,
                     List<String> path,
                     List<List<String>> result) {

        path.add(word);

        if (word.equals(beginWord)) {

            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            result.add(temp);

        } else {

            for (String parent : parents.getOrDefault(word, Collections.emptyList())) {
                dfs(parent, beginWord, parents, path, result);
            }
        }

        path.remove(path.size() - 1);
    }
}