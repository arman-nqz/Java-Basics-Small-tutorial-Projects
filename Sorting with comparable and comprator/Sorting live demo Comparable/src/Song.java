public class Song implements Comparable{
    private String title;

    //constructor
    public Song(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }

    @Override
    public String toString(){
        return title;
    }

    //compareTo method for sorting
    public int compareTo(Song other){
        return this.title.compareTo(other.title);
    }


    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
