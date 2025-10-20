/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.lang.Exception;
import model.no;

public class segchance<T> {
    private no<T> inicio = null;

public no<T> last() throws IllegalArgumentException{
    if (this.inicio == null)
        throw new IllegalArgumentException("nao existe fila");
    no<T> buffer = this.inicio;
    while (buffer.getProximo() != null)
        buffer = buffer.getProximo();
    return buffer;
                
}    
    
public void enqueue(T elemento){
no<T> buffer = new no<>(elemento);
if (this.inicio == null){
this.inicio = buffer; }
else{
    this.last().setProximo(buffer);
}
}
public no<T> dequeue(){
if (this.inicio == null){
return null;
}
no<T> primeiro = this.inicio;
this.inicio = primeiro.getProximo();
return primeiro;
}

@Override
public String toString(){
    if (this.inicio == null ){
    return "[]";
            }
    StringBuilder builder = new StringBuilder("[");
    no<T> buffer = this.inicio;
    builder.append(buffer.getValor());
    while(buffer.getProximo() != null){
        builder.append(",");
        buffer = buffer.getProximo();
        builder.append(buffer.getProximo());
        
    }
    builder.append("]");
    return builder.toString();

}




























}
