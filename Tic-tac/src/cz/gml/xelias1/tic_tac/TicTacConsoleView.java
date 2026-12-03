/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cz.gml.xelias1.tic_tac;

/**
 *
 * @author xelias1
 */
public class TicTacConsoleView implements TicTacListener{
    private TicTacModel m;
    
    @Override
    public void callback() {
        System.out.println(m);
    }
    
    public void main(){
        this.m = new TicTacModel(3, 3);
        callback();
        m.registerListener(this);
        m.setTileType(1, 1, TicTacType.CROSS);
        m.setTileType(0, 1, TicTacType.CIRCLE);
        m.setTileType(2, 2, TicTacType.CROSS);
        m.setTileType(0, 0, TicTacType.CIRCLE);
        m.setTileType(0, 1, TicTacType.CROSS);
        m.setTileType(2, 1, TicTacType.CIRCLE);
        m.setTileType(2, 0, TicTacType.CROSS);
        m.setTileType(0, 2, TicTacType.CIRCLE);
    }
}
