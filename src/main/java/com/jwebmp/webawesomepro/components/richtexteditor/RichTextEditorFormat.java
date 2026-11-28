package com.jwebmp.webawesomepro.components.richtexteditor;

public enum RichTextEditorFormat
{
    Html("html"),
    Markdown("markdown");

    private final String token;

    RichTextEditorFormat(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
