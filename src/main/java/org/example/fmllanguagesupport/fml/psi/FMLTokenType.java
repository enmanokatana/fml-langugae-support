package org.example.fmllanguagesupport.fml.psi;

import com.intellij.psi.tree.IElementType;
import org.example.fmllanguagesupport.fml.FMLLanguage;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

public class FMLTokenType extends IElementType {

    public FMLTokenType(@NotNull @NonNls String debugName) {
        super(debugName, FMLLanguage.INSTANCE);
    }

    @Override
    public String toString() {
        return "FMLTokenType." + super.toString();
    }
}