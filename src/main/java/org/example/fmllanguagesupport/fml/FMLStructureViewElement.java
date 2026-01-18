package org.example.fmllanguagesupport.fml;


import com.intellij.ide.structureView.StructureViewTreeElement;
import com.intellij.ide.util.treeView.smartTree.TreeElement;
import com.intellij.navigation.ItemPresentation;
import com.intellij.navigation.NavigationItem;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import org.example.fmllanguagesupport.fml.structure.FMLStructureElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FMLStructureViewElement implements StructureViewTreeElement {

    private final PsiElement element;
    private final FMLStructureElement.ElementType elementType;
    private final String name;

    public FMLStructureViewElement(PsiElement element) {
        this(element, FMLStructureElement.ElementType.FILE, element instanceof PsiFile ? ((PsiFile) element).getName() : "");
    }

    public FMLStructureViewElement(PsiElement element, FMLStructureElement.ElementType type, String name) {
        this.element = element;
        this.elementType = type;
        this.name = name;
    }

    @Override
    public Object getValue() {
        return element;
    }

    @Override
    public void navigate(boolean requestFocus) {
        if (element instanceof NavigationItem) {
            ((NavigationItem) element).navigate(requestFocus);
        }
    }

    @Override
    public boolean canNavigate() {
        return element instanceof NavigationItem && ((NavigationItem) element).canNavigate();
    }

    @Override
    public boolean canNavigateToSource() {
        return element instanceof NavigationItem && ((NavigationItem) element).canNavigateToSource();
    }

    @NotNull
    @Override
    public ItemPresentation getPresentation() {
        return new ItemPresentation() {
            @Nullable
            @Override
            public String getPresentableText() {
                return name;
            }

            @Nullable
            @Override
            public String getLocationString() {
                // Show element type
                switch (elementType) {
                    case MODEL:
                        return "model";
                    case CONCEPT:
                        return "concept";
                    case ENUM:
                        return "enum";
                    case EVENT:
                        return "event";
                    case METHOD:
                        return "method";
                    case PROPERTY:
                        return "property";
                    default:
                        return null;
                }
            }

            @Nullable
            @Override
            public Icon getIcon(boolean unused) {
                switch (elementType) {
                    case MODEL:
                    case CONCEPT:
                        return FMLIcons.FILE;
                    default:
                        return null;
                }
            }
        };
    }

    @Override
    public TreeElement @NotNull [] getChildren() {
        if (!(element instanceof PsiFile)) {
            return EMPTY_ARRAY;
        }

        List<TreeElement> children = new ArrayList<>();
        String text = element.getText();

        parseModels(text, children);

        return children.toArray(new TreeElement[0]);
    }

    private void parseModels(String text, List<TreeElement> children) {
        Pattern modelPattern = Pattern.compile("model\\s+(\\w+)\\s*\\{");
        Matcher modelMatcher = modelPattern.matcher(text);

        while (modelMatcher.find()) {
            String modelName = modelMatcher.group(1);
            int startOffset = modelMatcher.start();
            int braceStart = modelMatcher.end() - 1;

            int braceEnd = findMatchingBrace(text, braceStart);

            if (braceEnd > 0) {
                PsiElement modelElement = element.findElementAt(startOffset);
                if (modelElement != null) {
                    FMLModelStructureElement modelStructure = new FMLModelStructureElement(
                            modelElement,
                            modelName,
                            text.substring(braceStart + 1, braceEnd)
                    );
                    children.add(modelStructure);
                }
            }
        }
    }

    private int findMatchingBrace(String text, int openBracePos) {
        int depth = 1;
        for (int i = openBracePos + 1; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') depth++;
            else if (c == '}') {
                depth--;
                if (depth == 0) return i;
            }
        }
        return -1;
    }

    private class FMLModelStructureElement extends FMLStructureViewElement {
        private final String bodyContent;

        public FMLModelStructureElement(PsiElement element, String name, String bodyContent) {
            super(element, FMLStructureElement.ElementType.MODEL, name);
            this.bodyContent = bodyContent;
        }

        @Override
        public TreeElement @NotNull [] getChildren() {
            List<TreeElement> children = new ArrayList<>();

            parseConcepts(bodyContent, children);

            parseEnums(bodyContent, children);

            parseEvents(bodyContent, children);

            return children.toArray(new TreeElement[0]);
        }

        private void parseConcepts(String content, List<TreeElement> children) {
            Pattern pattern = Pattern.compile("concept\\s+(\\w+)");
            Matcher matcher = pattern.matcher(content);

            while (matcher.find()) {
                String name = matcher.group(1);
                int offset = matcher.start();
                PsiElement conceptElement = element.findElementAt(element.getTextRange().getStartOffset() + offset);
                if (conceptElement != null) {
                    children.add(new FMLStructureViewElement(
                            conceptElement,
                            FMLStructureElement.ElementType.CONCEPT,
                            name
                    ));
                }
            }
        }

        private void parseEnums(String content, List<TreeElement> children) {
            Pattern pattern = Pattern.compile("enum\\s+(\\w+)");
            Matcher matcher = pattern.matcher(content);

            while (matcher.find()) {
                String name = matcher.group(1);
                int offset = matcher.start();
                PsiElement enumElement = element.findElementAt(element.getTextRange().getStartOffset() + offset);
                if (enumElement != null) {
                    children.add(new FMLStructureViewElement(
                            enumElement,
                            FMLStructureElement.ElementType.ENUM,
                            name
                    ));
                }
            }
        }

        private void parseEvents(String content, List<TreeElement> children) {
            Pattern pattern = Pattern.compile("event\\s+(\\w+)");
            Matcher matcher = pattern.matcher(content);

            while (matcher.find()) {
                String name = matcher.group(1);
                int offset = matcher.start();
                PsiElement eventElement = element.findElementAt(element.getTextRange().getStartOffset() + offset);
                if (eventElement != null) {
                    children.add(new FMLStructureViewElement(
                            eventElement,
                            FMLStructureElement.ElementType.EVENT,
                            name
                    ));
                }
            }
        }
    }
}