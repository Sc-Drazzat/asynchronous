import java.time.Year;
import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("OOP course",2025,50, "HD"));
        items.add(new VideoLecture("Sociology",2025,50, "4K"));
        items.add(new PodcastEpisode("Ted Talk", 2010, 90, "Simon Sinek"));
        items.add(new PodcastEpisode("Astronomy", 2024, 150, "Vladimir Surdin"));
        int currentYear = Year.now().getValue();

        for(ContentItem item : items){
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));
            if(item instanceof Downloadable downloadable){
                downloadable.download();
                System.out.println("Max DownloadPerDay=" + downloadable.getMaxDownloadsPerDay());
            }
        }
    }

    public static class VideoLecture extends ContentItem implements Downloadable{
        private String quality;

        public VideoLecture(String title,int year, int durationMinutes, String quality) {
            super(title, year, durationMinutes);
            setQuality(quality);
        }
        public String getQuality() {
            return quality;
        }
        public void setQuality(String quality) {
            if (quality == null || quality.isEmpty()) {
                throw new IllegalArgumentException("Quality cannot be null or empty");
            }
            this.quality = quality;
        }
        @Override
        public double getLicenseCost(int currentYear){
            int age = getAge(currentYear);
            if  (age <= 2) {
                return 0.05*getDurationMinutes()+5;
            }
            else{
                return 0.05*getDurationMinutes()+2;
            }
        }
        @Override
        public String toString() {
            return super.toString() + " quality=" + getQuality();
        }
        @Override
        public void download() {
            System.out.println("Downloading Video in "+getQuality());
        }

        @Override
        public int getMaxDownloadsPerDay() {
            return 3;
        }
    }
}
