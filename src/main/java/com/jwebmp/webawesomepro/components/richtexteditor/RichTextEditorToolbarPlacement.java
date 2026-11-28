package com.jwebmp.webawesomepro.components.richtexteditor;

public enum RichTextEditorToolbarPlacement
{
    Top("top"),
    Bottom("bottom");

    private final String token;

    RichTextEditorToolbarPlacement(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
