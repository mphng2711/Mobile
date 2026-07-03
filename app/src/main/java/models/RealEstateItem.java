package models;

public class RealEstateItem {
    private String title;
    private String thumb;
    private String url;
    private String price;
    private String location;

    public RealEstateItem(String title, String thumb, String url, String price, String location) {
        this.title = title;
        this.thumb = thumb;
        this.url = url;
        this.price = price;
        this.location = location;
    }

    public String getTitle() { return title; }
    public String getThumb() { return thumb; }
    public String getUrl() { return url; }
    public String getPrice() { return price; }
    public String getLocation() { return location; }
}
