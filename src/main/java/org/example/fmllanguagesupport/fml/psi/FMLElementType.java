package org.example.fmllanguagesupport.fml.psi;

import com.intellij.psi.tree.IElementType;
import org.example.fmllanguagesupport.fml.FMLLanguage;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

public class FMLElementType extends IElementType {

    public FMLElementType(@NotNull @NonNls String debugName) {
        super(debugName, FMLLanguage.INSTANCE);
    }
}