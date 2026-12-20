package org.catajomb;

import java.util.List;
import org.catajomb.engine.HelpPages;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HelpPagesTest {
    @Test
    void zeroPagesWhenEmptyString() {
        HelpPages helpPages = new HelpPages("");
        assertEquals(0, helpPages.getNumberOfPages());
    }

    @Test
    void twoRegularPages() {
        HelpPages helpPages = new HelpPages(
                "First line\n^Centered second line\n\nFourth and last line\n@First line of second page\nSecond and last line\n@\n@");
        assertEquals(2, helpPages.getNumberOfPages());

        List<HelpPages.HelpLine> page0 = helpPages.getPage(0);
        assertEquals(4, page0.size());
        assertEquals("First line", page0.get(0).line());
        assertFalse(page0.get(0).centered());
        assertEquals("Centered second line", page0.get(1).line());
        assertTrue(page0.get(1).centered());

        List<HelpPages.HelpLine> page1 = helpPages.getPage(1);
        assertEquals(2, page1.size());
    }
}
