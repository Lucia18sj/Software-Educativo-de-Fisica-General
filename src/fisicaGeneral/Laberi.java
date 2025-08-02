/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fisicaGeneral;


import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author usuario
 */
public class Laberi {
    static int[] cableUno = {-1,-1};
    static int[] cableDos ={-1,-1};
    static int [][] mapa ={
        {1,1,1,1,1,1,1,1,1,1,1,1},
        {1,2,1,0,0,0,0,0,1,0,3,1},
        {1,0,1,1,1,1,0,0,1,0,0,1},
        {1,0,0,0,0,0,0,0,0,0,0,1},
        {1,0,1,0,0,0,1,0,0,1,0,1},
        {1,0,1,1,1,0,1,0,0,1,0,1},
        {1,0,0,0,0,0,1,0,0,1,0,1},
        {1,0,1,1,0,1,1,1,1,1,0,1},
        {1,0,1,0,0,0,0,0,0,1,1,1},
        {1,0,1,1,1,1,1,0,0,1,0,1},
        {1,0,0,0,0,0,1,0,0,1,0,1},
        {1,1,1,1,0,0,1,0,0,0,0,1},
        {1,0,1,0,0,0,1,0,0,1,0,1},
        {1,0,1,0,1,0,1,1,0,1,0,1},
        {1,0,0,0,1,0,1,0,0,1,0,1},
        {1,1,1,1,1,0,1,0,0,1,0,1},
        {1,1,6,0,0,0,1,0,1,4,0,1},
        {1,1,1,1,1,1,1,1,1,1,1,1},
    };
    static JButton[][] botones = new JButton[mapa.length][mapa[0].length];
    static JFrame laberinto = new JFrame();
    static Color muro = Color.black;
    static Color piso = Color.white;
    static Color cable1 = Color.blue;
    static Color cable2 = Color.green;
    static Color menos = Color.blue;
    static Color mas = Color.green;
    static JButton btn = new JButton();
    
    public static void main(String args[]) {
        laberinto.setSize(800,800);
        laberinto.setLocationRelativeTo(null);
        laberinto.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
        for(int i=0; i<mapa.length;i++){
            for(int j=0;j<mapa[0].length;j++){
                
                if(mapa[i][j]==0){
                    btn.setBackground(piso);
                }if(mapa[i][j]==1){
                    btn.setBackground(muro);
                }if(mapa[i][j]==2){
                    btn.setBackground(cable1);
                    cableUno[0]=i;
                    cableUno[1]=j;
                }if(mapa[i][j]==4){
                    btn.setBackground(menos);
                }if(mapa[i][j]==3){
                    btn.setBackground(cable2);
                    cableDos[0]=i;
                    cableDos[1]=j;
                }if(mapa[i][j]==6){
                    btn.setBackground(mas);
                }
                laberinto.add(btn);
                
                btn.addActionListener(new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JButton botonP = (JButton)e.getSource();
                        Color botonColor = botonP.getBackground();
                        if(botonColor.equals(piso)){
                            avanzar(botonP);
                        }if(botonColor.equals(muro)){
                            
                        }if(botonColor.equals(cable1)){
                            
                        }if(botonColor.equals(cable2)){
                            
                        }
                        }
                    
                });
                botones[i][j] = btn;
            }
        }
        
        laberinto.setLayout(new GridLayout(mapa.length, mapa[0].length));
        laberinto.setVisible(true);
        
    }
    static int[] obtener( JButton botonP){
        int [] coordenadas = {-1,-1};
        for(int i=0; i<botones.length;i++){
            for(int j=0;j<botones[0].length;j++){
                if(botones[i][j].equals(botonP)){
                    coordenadas[0]=i;
                    coordenadas[1]=j;
                    break;
                }
            }
            if(coordenadas[0]>-1){
                break;
            }
        }
            
        return coordenadas;
    }
    static void avanzar(JButton botonP){
        int [] posicion = obtener(botonP);
        JButton jugadorBoton = botones[cableUno[0]][cableUno[1]];
        jugadorBoton.setBackground(piso);
        
        if(botonP.equals(piso)){
            jugadorBoton.setBackground(piso);
            botonP.setBackground(cable1);
            cableUno[0] = posicion[0];
            cableUno[1] = posicion[1];
        }if(botonP.equals(menos)){
            JOptionPane.showMessageDialog(null, "Ganaste");
        }
        
    }
}
