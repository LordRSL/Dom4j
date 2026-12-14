package th.ac.ku.eng.kps.cpe.lab1.model;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class object {

	public static void main(String[] args) throws Exception{
		List<BookStore> bookList = new ArrayList<>();
		BookStore b1 = new BookStore();
		b1.setIsbn("0123456001");
		b1.setTitle("Java For Dummies");
		b1.addAuthor("Tan Ah Teck");
		b1.addCatagory("Programming");
		b1.setYear(2009);
		b1.setEdition((byte)7);
		b1.setPrice(19.99);
		bookList.add(b1);
		
		BookStore b2 = new BookStore();
		b2.setIsbn("0123456002");
		b2.setTitle("More Java For Dummies");
		b2.addAuthor("Tan Ah Teck");
		b2.addCatagory("Programming");
		b2.setYear(2008);
		b2.setPrice(25.99);
		bookList.add(b2);
		
		BookStore b3 = new BookStore();
		b3.setIsbn("0123456010");
		b3.setTitle("The Complete Guide to Fishing");
		b3.addAuthor("Bill Jones");
		b3.addAuthor("James Cook");
		b3.addAuthor("Mary Turing");
		b3.addCatagory("Fishing");
		b3.addCatagory("Leisure");
		b3.setLanguage("French");
		b3.setYear(2000);
		b3.setEdition((byte)2);
		b3.setPrice(49.99);
		bookList.add(b3);
		
		Document doc = DocumentFactory.getInstance().createDocument();
		doc.setXMLEncoding("UTF-8");
		doc.addComment(" bookstore.xml ");
		Element bookstore = doc.addElement("bookstore");
		
		for (BookStore b : bookList) {
            Element book = bookstore.addElement("book");
            book.addAttribute("ISBN", b.getIsbn());

            if (b.getTitle() != null) {
                book.addElement("title").addText(b.getTitle());
            }
            for (String author : b.getAuthor()) {
                book.addElement("author").addText(author);
            }
            for (String category : b.getCatagory()) {
                book.addElement("category").addText(category);
            }
            if (b.getLanguage() != null) {
                book.addElement("language").addText(b.getLanguage());
            }
            if (b.getYear() != null) {
                book.addElement("year").addText(String.valueOf(b.getYear()));
            }
            if (b.getEdition() != null) {
                book.addElement("edition").addText(String.valueOf(b.getEdition()));
            }
            if (b.getPrice() != null) {
                book.addElement("price").addText(String.valueOf(b.getPrice()));
            }
        }

        FileOutputStream fos =
                new FileOutputStream("bookstore.xml");

        OutputFormat format =
                OutputFormat.createPrettyPrint();

        XMLWriter writer = new XMLWriter(fos, format);

        writer.write(doc);
        writer.flush();
        writer.close();
		
		
	}
	
}
