/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllerSegChance;

import model.no;
import model.segchance;

public class NewClass {
    public NewClass() {
    super();
            }
    public String teste () throws Exception{
     segchance fila = new segchance();
    
     fila.enqueue(1);
          fila.enqueue(2);
               fila.enqueue(4);
                    fila.enqueue(8);

                    return fila.toString();

           
    }
    
}
