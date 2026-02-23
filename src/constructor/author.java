/* wap for the requirement
a.prm for Author
b.Author characteristics are Author name,book title,book price.
c.crt a method to display author details
 */
package constructor;

public class author
{
    public String authorName;
    public String bookTitle;
    public int bookPrice;

public author(String authorName,String bookTitle,int bookPrice)
{
  this.authorName=authorName;
  this.bookTitle=bookTitle;
  this.bookPrice=bookPrice;
}
public void display()
{
    System.out.println("author details...starts");
    System.out.println("authorName:-"+authorName);
    System.out.println("bookTitle:-"+bookTitle);
    System.out.println("bookPrice:-"+bookPrice);
    System.out.println("author details....ends");
}
}
