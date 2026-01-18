package org.example.fmllanguagesupport.fml;

import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

public class FMLTokenType extends IElementType {
    public FMLTokenType(@NotNull String debugName) {
        super(debugName, FMLLanguage.INSTANCE);
    }

    @Override
    public String toString() {
        return "FMLTokenType." + super.toString();
    }
}