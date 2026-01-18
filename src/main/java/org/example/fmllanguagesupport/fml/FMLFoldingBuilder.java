package org.example.fmllanguagesupport.fml;

import com.intellij.lang.ASTNode;
import com.intellij.lang.folding.FoldingBuilderEx;
import com.intellij.lang.folding.FoldingDescriptor;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.PsiElement;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class FMLFoldingBuilder extends FoldingBuilderEx {

    @Override
    public FoldingDescriptor @NotNull [] buildFoldRegions(@NotNull PsiElement root, @NotNull Document document, boolean quick) {
        List<FoldingDescriptor> descriptors = new ArrayList<>();

        String text = document.getText();

        findBracePairs(root, descriptors);

        findCommentRegions(root, descriptors);

        return descriptors.toArray(new FoldingDescriptor[0]);
    }

    private void findBracePairs(PsiElement element, List<FoldingDescriptor> descriptors) {
        Stack<PsiElement> braceStack = new Stack<>();

        traverseElement(element, braceStack, descriptors);
    }

    private void traverseElement(PsiElement element, Stack<PsiElement> braceStack, List<FoldingDescriptor> descriptors) {
        if (element == null) return;

        IElementType type = element.getNode().getElementType();

        if (type == FMLTokenTypes.LBRACE) {
            braceStack.push(element);
        } else if (type == FMLTokenTypes.RBRACE && !braceStack.isEmpty()) {
            PsiElement openBrace = braceStack.pop();

            int startOffset = openBrace.getTextRange().getStartOffset();
            int endOffset = element.getTextRange().getEndOffset();

            if (endOffset > startOffset + 2) { // At least some content between braces
                TextRange range = new TextRange(startOffset, endOffset);
                descriptors.add(new FoldingDescriptor(openBrace.getNode(), range));
            }
        }

        for (PsiElement child : element.getChildren()) {
            traverseElement(child, braceStack, descriptors);
        }
    }

    private void findCommentRegions(PsiElement element, List<FoldingDescriptor> descriptors) {
        if (element == null) return;

        IElementType type = element.getNode().getElementType();

        if (type == FMLTokenTypes.COMMENT || type == FMLTokenTypes.DOC_COMMENT) {
            String text = element.getText();
            if (text.contains("\n") || text.startsWith("/*")) {
                TextRange range = element.getTextRange();
                if (range.getLength() > 5) { // Minimum comment size to fold
                    descriptors.add(new FoldingDescriptor(element.getNode(), range));
                }
            }
        }

        for (PsiElement child : element.getChildren()) {
            findCommentRegions(child, descriptors);
        }
    }

    @Nullable
    @Override
    public String getPlaceholderText(@NotNull ASTNode node) {
        IElementType type = node.getElementType();

        if (type == FMLTokenTypes.LBRACE) {
            return "{...}";
        }
        if (type == FMLTokenTypes.COMMENT) {
            return "//...";
        }
        if (type == FMLTokenTypes.DOC_COMMENT) {
            return "/**...*/";
        }
        return "...";
    }

    @Override
    public boolean isCollapsedByDefault(@NotNull ASTNode node) {
        return false;
    }
}