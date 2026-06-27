/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pc
 */
public class Ogrenci {
    private String name;
    private int not1;
    private int not2;
    public Ogrenci(String name,int not1, int not2){
        this.name=name;
        this.not1=not1;
        this.not2=not2;
    }
    public String getName(){
        return name;
    }
    public int getNot1(){
        return not1;
    }
    public int getNot2(){
        return not2;
    }
}