public class Category {
    public String name;
    public String comment;
    public String image;

    public Category(String name) {
        this.name = name;               //this чтобы использовать ссылку на обьект со второй строки
    }

    public void setName(String name) {
        this.name = name.toUpperCase();
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getComment() {
        return comment;
    }

    public String getImage() {
        return image;
    }
}
