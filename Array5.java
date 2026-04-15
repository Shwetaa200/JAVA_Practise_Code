// Count frequency of each element in array
class Array5{
    public static void main(String[] args){

        int arr[] = {23,1,2,7,4,2,3,6,7,8,9,1,0,10,23};

        HashMap<Integer,Integer>map=new HashMap<>();

        for(int x : arr){
            if(map.containsKey(x)){
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
        }
        for(int key : map.keySet()){
            System.out.println(key + "-->" + map.get(key));
        }
    }
}