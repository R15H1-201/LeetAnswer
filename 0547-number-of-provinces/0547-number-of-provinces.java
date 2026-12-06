class Solution {

    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;            
        boolean[] painted = new boolean[n];    
        int groups = 0;                        

        for (int person = 0; person < n; person++) {   
            if (!painted[person]) {
                groups++;                              
                paint(isConnected, person, painted);   
            }
        }

        return groups;                         
    }

    void paint(int[][] isConnected, int person, boolean[] painted) {

        painted[person] = true;                                        // tick this person

        for (int other = 0; other < isConnected.length; other++) {     // read across this person's row
            if (isConnected[person][other] == 1 && !painted[other]) {  // a friend who isn't ticked yet?
                paint(isConnected, other, painted);                    // then tick them too (and their friends)
            }
        }
    }
}