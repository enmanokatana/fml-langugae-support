package org.example.fmllanguagesupport.fml;


import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.intellij.lang.ASTNode;
import org.jetbrains.annotations.NotNull;

public class FMLPsiElement extends ASTWrapperPsiElement {

    public FMLPsiElement(@NotNull ASTNode node) {
        super(node);
    }
}