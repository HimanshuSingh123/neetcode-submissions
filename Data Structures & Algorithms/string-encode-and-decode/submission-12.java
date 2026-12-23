class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String str : strs){
            sb.append(str.length()).append('#').append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        int divider = 0;
        int index = 0;
        ArrayList<String> decode = new ArrayList<>();
        while(index < str.length()){
            divider = index;
            while('#' != str.charAt(divider)){
                divider++;
            }

            int length = Integer.parseInt(str.substring(index, divider));
            int start = divider + 1;
            int end = start + length;

            decode.add(str.substring(start,end));
            index = end;
        }

        return decode;
    }
}
