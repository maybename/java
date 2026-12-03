/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cz.gml.xelias1.tic_tac;

import java.awt.Graphics;
import java.awt.FlowLayout;
import java.awt.Dimension;

import javax.swing.JComponent;

/**
 *
 * @author xelias1
 */
public class TicTacPlan extends JComponent {

    private TicTacWidget[][] tiles;
    private int height, width;
    private TicTacModel model;
    private boolean model_seted = false;

    /**
     *
     * @param model
     */
    public void setModel(TicTacModel model) {
        this.model = model;
        height = model.getHeight();
        width = model.getWidth();
        tiles = new TicTacWidget[height][width];
        this.removeAll();
        setLayout(new FlowLayout());
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                TicTacWidget tile = new TicTacWidget();
                tiles[i][j] = tile;
                add(tile);
            }
        }
        model_seted = true;
    }

    public TicTacPlan() {
        height = 3;
        width = 3;
        tiles = new TicTacWidget[height][width];
        setLayout(new FlowLayout());
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                TicTacWidget tile = new TicTacWidget();
                tiles[i][j] = tile;
                add(tile);
            }
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        int a = Math.min(this.getSize().width / width, this.getSize().height / height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x].setLocation(a*x, a*y);
                tiles[y][x].setSize(new Dimension(a, a));
                if(model_seted){
                    tiles[y][x].setType(model.getTileType(x,y));
                } else {
                    tiles[y][x].setType(TicTacType.NONE);
                }
            }
        }
    }

}
