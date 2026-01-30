package org.example.fmllanguagesupport.fml;

import com.intellij.openapi.fileTypes.LanguageFileType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class FMLFileType extends LanguageFileType {
    public static final FMLFileType INSTANCE = new FMLFileType();

    private FMLFileType() {
        super(FMLLanguage.INSTANCE);
    }

    @NotNull
    @Override
    public String getName() {
        return "FML File";
    }

    @NotNull
    @Override
    public String getDescription() {
        return "Federation modeling language file";
    }

    @NotNull
    @Override
    public String getDefaultExtension() {
        return "fml";
    }

    @Nullable
    @Override
    public Icon getIcon() {
        return FMLIcons.FILE;
    }
}