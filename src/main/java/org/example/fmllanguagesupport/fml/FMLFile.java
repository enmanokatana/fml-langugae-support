package org.example.fmllanguagesupport.fml;


import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;

public class FMLFile extends PsiFileBase {

    public FMLFile(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, FMLLanguage.INSTANCE);
    }

    @NotNull
    @Override
    public FileType getFileType() {
        return FMLFileType.INSTANCE;
    }

    @Override
    public String toString() {
        return "FML File";
    }
}