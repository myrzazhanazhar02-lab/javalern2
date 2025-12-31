import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {

        ArrayList<ContentItem> list = new ArrayList<>();

        list.add(new VideoLecture("Java Intro", 2023, 60, "HD"));
        list.add(new VideoLecture("OOP Basics", 2022, 90, "4K"));
        list.add(new PodcastEpisode("Tech Talk", 2024, 40, "Alex"));
        list.add(new PodcastEpisode("Coding Life", 2021, 50, "Maria"));

        int currentYear = java.time.Year.now().getValue();

        for (ContentItem item : list) {
            System.out.println(item);
            System.out.println("License cost: " + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max per day: " + d.getMaxDownloadsPerDay());
            }

            System.out.println("--------");
        }
    }
}