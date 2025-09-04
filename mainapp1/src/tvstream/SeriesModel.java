package tvstream;

public class SeriesModel {

    public String SeriesId;
    public String SeriesName;
    public int SeriesAge;               // Age restriction (2–18)
    public int SeriesNumberOfEpisodes;  // Must be >=1

    public SeriesModel(String id, String name, int age, int episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }

    @Override
    public String toString() {
        return "ID: " + SeriesId +
               " | Name: " + SeriesName +
               " | Age Restriction: " + SeriesAge +
               " | Episodes: " + SeriesNumberOfEpisodes;
    }
}
