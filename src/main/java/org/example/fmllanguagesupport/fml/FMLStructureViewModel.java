package org.example.fmllanguagesupport.fml;


import com.intellij.ide.structureView.StructureViewModelBase;
import com.intellij.ide.structureView.StructureViewTreeElement;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;

public class FMLStructureViewModel extends StructureViewModelBase {

    public FMLStructureViewModel(@NotNull PsiFile psiFile) {
        super(psiFile, new FMLStructureViewElement(psiFile));
    }

    @Override
    protected Class<?> @NotNull [] getSuitableClasses() {
        return new Class[]{PsiFile.class};
    }
}