class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int s=0;
            int e = image.length-1;
            while(s<=e){
                image[i][s]^=1;
                if(s!=e)
                image[i][e]^=1;
                int temp=image[i][s];
                image[i][s]=image[i][e];
                image[i][e]=temp;
                s++;
                e--;
            }
        }
        return image;
    }
}