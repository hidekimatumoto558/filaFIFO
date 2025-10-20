/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class no<T> {
    
    private T valor;
    private no<T> proximo;

   public no(T valor){
       this.proximo = null;
       this.valor = valor;
   
   }
    public T getValor() {
        return valor;
    }

   
    public no<T> getProximo() {
        return proximo;
    }

    
    public void setValor(T valor) {
        this.valor = valor;
    }

    
    public void setProximo(no<T> proximo) {
        this.proximo = proximo;
    }
    
    @Override
    public String toString(){
    return valor.toString();
    }
    
    
}
