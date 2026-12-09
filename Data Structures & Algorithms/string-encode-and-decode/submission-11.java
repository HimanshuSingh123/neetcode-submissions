class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            String strConv = Integer.toString(str.length());
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        ArrayList<String> al = new ArrayList<>();
        while(i < str.length()){
            int tracker = i;
            while(str.charAt(i) != '#'){
                i = i + 1;
            }

            int length = Integer.parseInt(str.substring(tracker, i));
            int start = i + 1;
            int end = start + length;

            String string = str.substring(start,end);

            al.add(string);

            i = end;
        }
        return al;
    }
}
