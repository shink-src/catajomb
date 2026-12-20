package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Parses text help files delimited by '@' page markers and '^' centered line markers.
 */
public class HelpPages {
    public record HelpLine(String line, boolean centered) {
    }

    private static final char END_OF_PAGE_MARKER = '@';
    private static final char CENTERED_LINE_MARKER = '^';
    private static final char END_OF_LINE_MARKER = '\n';
    private static final char RETURN_MARKER = '\r';

    private static final List<List<HelpLine>> HELP_FILE_NOT_FOUND_PAGES = List.of(
            List.of(
                    new HelpLine("", true),
                    new HelpLine("Error loading HELP file.", true),
                    new HelpLine("", true),
                    new HelpLine("Press ESC", true)));

    private final List<List<HelpLine>> pages = new ArrayList<>();

    public HelpPages() {
        pages.addAll(HELP_FILE_NOT_FOUND_PAGES);
    }

    public HelpPages(String helpText) {
        StringBuilder currentText = new StringBuilder();
        boolean centered = false;
        List<HelpLine> currentPage = new ArrayList<>();
        int charIndex = 0;
        while (charIndex < helpText.length()) {
            char currentChar = helpText.charAt(charIndex);
            if (currentChar == END_OF_PAGE_MARKER) {
                if (!currentPage.isEmpty() && (currentPage.size() != 1 || !currentPage.get(0).line().isEmpty())) {
                    pages.add(Collections.unmodifiableList(new ArrayList<>(currentPage)));
                }
                currentPage.clear();
                if (charIndex < helpText.length() - 1 && helpText.charAt(charIndex + 1) == RETURN_MARKER) {
                    charIndex++;
                }
                if (charIndex < helpText.length() - 1 && helpText.charAt(charIndex + 1) == END_OF_LINE_MARKER) {
                    charIndex++;
                }
            } else if (currentChar == END_OF_LINE_MARKER) {
                currentPage.add(new HelpLine(currentText.toString(), centered));
                currentText.setLength(0);
                centered = false;
            } else if (currentChar == RETURN_MARKER) {
                // ignore
            } else if (currentChar == CENTERED_LINE_MARKER) {
                centered = true;
            } else {
                currentText.append(currentChar);
            }
            charIndex++;
        }
    }

    public int getNumberOfPages() {
        return pages.size();
    }

    public List<HelpLine> getPage(int pageIndex) {
        if (pages.isEmpty()) {
            return Collections.emptyList();
        }
        int index = (pageIndex >= 0 && pageIndex < pages.size()) ? pageIndex : 0;
        return pages.get(index);
    }
}
