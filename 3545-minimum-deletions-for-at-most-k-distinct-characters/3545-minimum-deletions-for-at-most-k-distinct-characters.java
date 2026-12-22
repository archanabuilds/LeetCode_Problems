class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm = new HashMap<>();
        
        for(char ch : s.toCharArray())
        {
          hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();

        for(int count : hm.values())
        {
            list.add(count);
        }
        Collections.sort(list);

        int ans = 0;
        for(int i = 0; i < list.size() - k; i++)
        {
            ans += list.get(i);
        }
      return ans;
    }
}