import models.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BookTest {

	//G
	@Test
	public void test2EqualBooks() {
        Book book1 = new Book (1, "Tulipe's Garden", "Papillon", "", "", 260);
        Book book2 = new Book (1, "Tulipe's Garden", "Papillon", "", "", 260);

        assertEquals(book1, book2);
	}

	//G
	@Test
	public void test2NonEqualBooks() {
        Book book1 = new Book (1, "Tulipe's Garden", "Papillon", "", "", 260);
        Book book2 = new Book (2, "Stansted's Farm", "Bambi", "", "", 300);

        assertNotEquals(book1, book2);
	}

}
