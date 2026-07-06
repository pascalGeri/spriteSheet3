/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btaahaus.spritesheet3;

import com.almasb.fxgl.core.math.FXGLMath;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.texture.AnimatedTexture;
import com.almasb.fxgl.texture.AnimationChannel;
import javafx.geometry.Point2D;
import javafx.util.Duration;

/**
 *
 * @author Administrator
 */
public class SpriteSheetComponent extends Component{
    private int speed; //Wird verwendet für die Überüfung, ob der Player sich bewegt. 
    //Zuerst wird eine animierte Texture deklariert
    private AnimatedTexture texture; 
    //Eine animierte Texture kann verschiedene Chanel besitzen, die jeweils einen Zustand der Texture wie gehen oder stehen darstellen
    private AnimationChannel chanelWalk, chanelStay; 
    /*Im AnimationsComponent Constructor setzen wir die Wert source, Nummer der Rahmen in Reihe, EinzelrahmenBreite, Einzelrahmenhöhe, Dauer der Animation
   , StartFrame und endFrame*/
    public SpriteSheetComponent(){
        chanelWalk = new AnimationChannel(FXGL.image("dude.png"), 4, 32, 42, Duration.seconds(1), 0, 3); 
        chanelStay = new AnimationChannel(FXGL.image("dude.png"), 4, 32, 42, Duration.seconds(1), 1,1); 
        texture = new AnimatedTexture(chanelStay ); //Hier wird das Standbild der Animationstexture zugewiesen. 
       
    }
    @Override
    public void onAdded(){
        System.out.println("Gestartet");
        //die folgenden Aktion werden in der onAdded-Methode ausgeführt, weil im Konstruktor die Entity noch nicht bekannt ist. 
        
        //mit entity hat man Zugriff auf die Entity, der diese Component zugewiesen wurde. 
        //Jede Entity besitzt verschiedene Components von sich aus: 
        //TransformComponent verwaltet Position, Rotation und Skalierung, Man kann sich die TransformComponent wie das Koordinatensystem der Entity vorstellen. 
        //Mit setScaleOrigin wird festgelegt, um welchen Punkt die Skalierung erfolgt. 
        entity.getTransformComponent().setScaleOrigin(new Point2D(16, 21)); //heir wird der Skalierungspunkt gesetzt
        //Die viewComponent verwaltet die grafische Darstellung der Entity. Hier wird ein Bild zur Entity hinzugefügt
        entity.getViewComponent().addChild(texture); 
    }
    @Override
    public void onUpdate(double tpf){
        entity.translateX(speed * tpf);
        if(speed != 0){
            if(texture.getAnimationChannel() == chanelStay){
                texture.loopAnimationChannel(chanelWalk); //spiele die Animation dauerhaft ab, wenn speed != 0 und die Animationsloop noch nicht eingeschaltet ist
            }
            speed = (int) (speed *0.9); //Das führt bei jedem Frame zu einer kleinen Verlangsamung des Spielers, so dass es zu einer leichten Bremswirkung kommt.
            if(FXGLMath.abs(speed) < 1){ //setzt den Absolut-wert ohne Vorzeichen
                texture.loopAnimationChannel(chanelStay);
            }
        }
    }
    public void moveRight(){
        speed = 150; 
        getEntity().setScaleX(1);
    }
    public void moveLeft(){
        speed = -150; 
        getEntity().setScaleX(-1); //Das dreht die Skalierung um
    }
}
