package com.jwebmp.webawesomepro.components.richtexteditor;

public enum RichTextEditorAppearance
{
    Filled("filled"),
    Outlined("outlined"),
    FilledOutlined("filled-outlined");

    private final String token;

    RichTextEditorAppearance(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
