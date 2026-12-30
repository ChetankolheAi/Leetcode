class Solution {
    int AliceTotal = 0;
    int BobTotal = 0;
    //1.Alice;
    //0.Bob;
    boolean isAlice = false;
    boolean isBob = false;
    public void Solve(int[] piles , int i ,int j, int turn , int ToWin)
    {
        if(i>=piles.length || j<0)return;
    
        if(!isAlice && !isBob && AliceTotal >= ToWin) isAlice = true;
        else if(!isAlice && !isBob && BobTotal >= ToWin) isBob = true;
        
        if(turn == 1)
        {    
            if(piles[i]>=piles[j])
            {
                AliceTotal += piles[i];
                Solve(piles , i+1 , j , 0 , ToWin);
            }
            else if(piles[i]<piles[j])
            {
                AliceTotal += piles[j];
                Solve(piles , i , j-1 , 0 , ToWin);
            }
        }
        if(turn == 0)
        {
            if(piles[i]>=piles[j])
            {
                AliceTotal += piles[i];
                Solve(piles , i+1 , j , 1 , ToWin);
            }
            else if(piles[i]<piles[j])
            {
                AliceTotal += piles[j];
                Solve(piles , i , j-1 , 1 , ToWin);
            }
        }

    }
    public boolean stoneGame(int[] piles) {
    
        int runsToWin = 0;
    
        for(int i=0;i<piles.length;i++) runsToWin+=piles[i];
    
        Solve(piles , 0 ,piles.length-1, 1 , runsToWin/2);

        if(isAlice || isBob) return true;
    
        return false;
    
    }
}