package org.example.fmllanguagesupport.fml;


import com.intellij.openapi.util.IconLoader;

import javax.swing.*;

public class FMLIcons {
    public static final Icon FILE = loadIcon();

    private static Icon loadIcon() {
        try {
            return IconLoader.getIcon("/icons/fml.png", FMLIcons.class);
        } catch (Exception e) {
            return IconLoader.getIcon("/fileTypes/text.svg", FMLIcons.class);
        }
    }
}