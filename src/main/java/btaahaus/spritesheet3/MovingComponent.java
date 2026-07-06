/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btaahaus.spritesheet3;

import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.entity.components.TransformComponent;

/**
 *
 * @author Administrator
 */
public class MovingComponent extends Component {
    public TransformComponent position; 
    public double speed = 0; 
    
    @Override
    public void onUpdate(double tpf){
        speed = 60 * tpf; 
    }
    public void up (){
        position.translateY(- 5 * speed);
    }
    public void down (){
        position.translateY(5 * speed);
    }
    public void right(){
        position.translateX( 5 * speed);
    }
    public void left (){
        position.translateX(-5 * speed);
    }
    
}
