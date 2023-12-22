package com.basicsyntax.logic;

public final class BasicComponent {
    private final String comp;

    public BasicComponent(){this.comp = "BasicComponent";}

    public BasicComponent(String comp){
        this.comp = comp;
    }

    public String getComponent(){
        return this.comp;
    }
}
