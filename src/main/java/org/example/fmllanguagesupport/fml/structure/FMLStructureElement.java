package org.example.fmllanguagesupport.fml.structure;


import com.intellij.psi.PsiElement;

public class FMLStructureElement {
    private final PsiElement element;
    private final ElementType type;
    private final String name;

    public enum ElementType {
        FILE,
        MODEL,
        CONCEPT,
        ENUM,
        EVENT,
        METHOD,
        PROPERTY
    }

    public FMLStructureElement(PsiElement element, ElementType type, String name) {
        this.element = element;
        this.type = type;
        this.name = name;
    }

    public PsiElement getElement() {
        return element;
    }

    public ElementType getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}