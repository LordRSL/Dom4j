package th.ac.ku.eng.kps.cpe.lab1.model;

import java.util.ArrayList;
import java.util.List;

public class BookStore {

    private String isbn;
    private String title;
    private List<String> author = new ArrayList<>();
    private List<String> catagory = new ArrayList<>();
    private Integer year;
    private Byte edition;
    private Double price;
    private String language;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getAuthor() {
        return author;
    }

    public void addAuthor(String author) {
        this.author.add(author);
    }

    public List<String> getCatagory() {
        return catagory;
    }

    public void addCatagory(String catagory) {
        this.catagory.add(catagory);
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Byte getEdition() {
        return edition;
    }

    public void setEdition(Byte edition) {
        this.edition = edition;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}
    
    
    
}