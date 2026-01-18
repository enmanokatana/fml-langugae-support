package org.example.fmllanguagesupport.fml;

import  com.intellij.lang.Language;

public class FMLLanguage extends Language {
    public static final FMLLanguage INSTANCE = new FMLLanguage();

    private FMLLanguage() {
        super("FML");
    }
}