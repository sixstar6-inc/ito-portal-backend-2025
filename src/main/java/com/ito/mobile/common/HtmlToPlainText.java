package com.ito.mobile.common;

import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeVisitor;

public class HtmlToPlainText {

    public static String getPlainText(org.jsoup.nodes.Element element) {
        FormattingVisitor formatter = new FormattingVisitor();
        element.traverse(formatter);
        return formatter.toString().trim();
    }

    private static class FormattingVisitor implements NodeVisitor {
        private final StringBuilder accum = new StringBuilder();

        @Override
        public void head(Node node, int depth) {
            if (node instanceof TextNode) {
                accum.append(((TextNode) node).text());
            }
        }

        @Override
        public void tail(Node node, int depth) {
            // Do nothing
        }

        @Override
        public String toString() {
            return accum.toString();
        }
    }
}
