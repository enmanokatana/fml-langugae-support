package org.example.fmllanguagesupport.fml;

import com.intellij.codeInsight.template.TemplateActionContext;
import com.intellij.codeInsight.template.TemplateContextType;
import org.jetbrains.annotations.NotNull;

public class FMLTemplateContextType extends TemplateContextType {

    protected FMLTemplateContextType() {
        super("FML", "FML");
    }

    @Override
    public boolean isInContext(@NotNull TemplateActionContext templateActionContext) {
        return templateActionContext.getFile().getLanguage().is(FMLLanguage.INSTANCE);
    }
}