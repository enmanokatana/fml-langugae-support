package org.example.fmllanguagesupport.fml;


import com.intellij.codeInsight.AutoPopupController;
import com.intellij.codeInsight.editorActions.TypedHandlerDelegate;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;

public class FMLTypedHandler extends TypedHandlerDelegate {

    @NotNull
    @Override
    public Result charTyped(char c, @NotNull Project project, @NotNull Editor editor, @NotNull PsiFile file) {
        // Debug information
        VirtualFile vFile = file.getVirtualFile();
        FileType fileType = vFile != null ? vFile.getFileType() : null;

//        System.out.println("=== FML Handler Debug ===");
//        System.out.println("Char typed: " + c);
//        System.out.println("File name: " + file.getName());
//        System.out.println("File extension: " + (vFile != null ? vFile.getExtension() : "null"));
//        System.out.println("File language: " + file.getLanguage());
//        System.out.println("File language ID: " + file.getLanguage().getID());
//        System.out.println("File type: " + (fileType != null ? fileType.getName() : "null"));
//        System.out.println("FML Language instance: " + FMLLanguage.INSTANCE);
//        System.out.println("Is FML? " + file.getLanguage().is(FMLLanguage.INSTANCE));
//        System.out.println("========================");

        if (!file.getLanguage().is(FMLLanguage.INSTANCE)) {
            //System.out.println("Not FML language, skipping");
            return Result.CONTINUE;
        }

        if (Character.isLetter(c) || c == '_') {
            // System.out.println(" Scheduling auto-popup for char: " + c);
            AutoPopupController.getInstance(project).scheduleAutoPopup(editor);
        }

        return Result.CONTINUE;
    }
}