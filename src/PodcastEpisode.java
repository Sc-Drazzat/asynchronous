public class PodcastEpisode extends ContentItem implements Downloadable {
    private String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        setHostName(hostName);
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        if (hostName == null || hostName.isEmpty()) {
            throw new IllegalArgumentException("hostName cannot be null or empty");
        }
        else this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear){
        int age = getAge(currentYear);
        if  (age <= 2) {
            return 0.03*getDurationMinutes()+3;
        }
        else{
            return 0.03*getDurationMinutes()+1;
        }
    }

    @Override
    public String toString() {
        return super.toString()+" hostName="+getHostName();
    }
    @Override
    public void download() {
        System.out.println("Downloading podcast hosted by "+getHostName());
    }
    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }
}
