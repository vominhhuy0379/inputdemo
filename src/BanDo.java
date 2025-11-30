/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class BanDo {
    public int[][] createLevel(int level) {

        if (level == 1)
            return new int[][] {
                {1,1,1,1,1,1},
                {1,1,1,1,1,1},
                {1,1,1,1,1,1}
            };

        if (level == 2)
            return new int[][] {
                {2,2,2,2,2,2},
                {2,1,1,1,2,2},
                {2,1,1,1,2,2}
            };

        return new int[][] {
            {2,2,2,2,2,2},
            {2,0,1,1,0,2},
            {2,1,1,1,1,2},
            {2,0,1,1,0,2}
        };
    }
}
