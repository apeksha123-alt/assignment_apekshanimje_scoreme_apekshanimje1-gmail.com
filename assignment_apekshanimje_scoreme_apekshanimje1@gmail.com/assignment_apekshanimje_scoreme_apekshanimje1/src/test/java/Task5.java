import org.junit.jupiter.api.Test;
import java.util.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.UndoableEditListener;
import javax.swing.text.*;

import static org.junit.jupiter.api.Assertions.*;

class Task5Test {

    @Test
    void shouldReturnInvalidForNullDocument() {
        DocumentValidator validator = new DocumentValidator();

        ValidationResult result = validator.validate(null);

        // Old code returned null
        // Fixed code returns invalid result
        assertNotNull(result);
        assertFalse(result.isValid());
    }

    @Test
    void shouldNotThrowExceptionInBatch() {
        DocumentValidator validator = new DocumentValidator();

        List<Document> docs = Arrays.asList(null, new Document() {
            @Override
            public int getLength() {
                return 0;
            }

            @Override
            public void addDocumentListener(DocumentListener listener) {

            }

            @Override
            public void removeDocumentListener(DocumentListener listener) {

            }

            @Override
            public void addUndoableEditListener(UndoableEditListener listener) {

            }

            @Override
            public void removeUndoableEditListener(UndoableEditListener listener) {

            }

            @Override
            public Object getProperty(Object key) {
                return null;
            }

            @Override
            public void putProperty(Object key, Object value) {

            }

            @Override
            public void remove(int offs, int len) throws BadLocationException {

            }

            @Override
            public void insertString(int offset, String str, AttributeSet a) throws BadLocationException {

            }

            @Override
            public String getText(int offset, int length) throws BadLocationException {
                return null;
            }

            @Override
            public void getText(int offset, int length, Segment txt) throws BadLocationException {

            }

            @Override
            public Position getStartPosition() {
                return null;
            }

            @Override
            public Position getEndPosition() {
                return null;
            }

            @Override
            public Position createPosition(int offs) throws BadLocationException {
                return null;
            }

            @Override
            public Element[] getRootElements() {
                return new Element[0];
            }

            @Override
            public Element getDefaultRootElement() {
                return null;
            }

            @Override
            public void render(Runnable r) {

            }
        });

        // Old code could fail silently or throw
        // Fixed code should handle gracefully
        assertDoesNotThrow(() -> validator.validateBatch(docs));
    }
}