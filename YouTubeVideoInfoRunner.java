class YouTubeVideoInfoRunner {
public static void main(String[] args){

YouTubeVideoInfo v1 = new YouTubeVideoInfo();
v1.setVideoId(1);
v1.setTitle("Java Tutorial");
v1.setChannelName("Code Academy");
v1.setViews(100000);
v1.setLikes(5000);
v1.setUploadDate("01-03-2026");
v1.setIsMonetized(true);
System.out.println(v1.getVideoId());
System.out.println(v1.getTitle());
System.out.println(v1.getChannelName());
System.out.println(v1.getViews());
System.out.println(v1.getLikes());
System.out.println(v1.getUploadDate());
System.out.println(v1.getIsMonetized());
System.out.println();

YouTubeVideoInfo v2 = new YouTubeVideoInfo();
v2.setVideoId(2);
v2.setTitle("Travel Vlog");
v2.setChannelName("WanderLife");
v2.setViews(250000);
v2.setLikes(12000);
v2.setUploadDate("02-03-2026");
v2.setIsMonetized(true);
System.out.println(v2.getVideoId());
System.out.println(v2.getTitle());
System.out.println(v2.getChannelName());
System.out.println(v2.getViews());
System.out.println(v2.getLikes());
System.out.println(v2.getUploadDate());
System.out.println(v2.getIsMonetized());
System.out.println();

YouTubeVideoInfo v3 = new YouTubeVideoInfo();
v3.setVideoId(3);
v3.setTitle("Cooking Recipe");
v3.setChannelName("Foodies");
v3.setViews(80000);
v3.setLikes(4000);
v3.setUploadDate("03-03-2026");
v3.setIsMonetized(false);
System.out.println(v3.getVideoId());
System.out.println(v3.getTitle());
System.out.println(v3.getChannelName());
System.out.println(v3.getViews());
System.out.println(v3.getLikes());
System.out.println(v3.getUploadDate());
System.out.println(v3.getIsMonetized());
System.out.println();

YouTubeVideoInfo v4 = new YouTubeVideoInfo();
v4.setVideoId(4);
v4.setTitle("Workout Tips");
v4.setChannelName("FitLife");
v4.setViews(150000);
v4.setLikes(7000);
v4.setUploadDate("04-03-2026");
v4.setIsMonetized(true);
System.out.println(v4.getVideoId());
System.out.println(v4.getTitle());
System.out.println(v4.getChannelName());
System.out.println(v4.getViews());
System.out.println(v4.getLikes());
System.out.println(v4.getUploadDate());
System.out.println(v4.getIsMonetized());
System.out.println();

YouTubeVideoInfo v5 = new YouTubeVideoInfo();
v5.setVideoId(5);
v5.setTitle("Gaming Stream");
v5.setChannelName("ProGamer");
v5.setViews(300000);
v5.setLikes(20000);
v5.setUploadDate("05-03-2026");
v5.setIsMonetized(true);
System.out.println(v5.getVideoId());
System.out.println(v5.getTitle());
System.out.println(v5.getChannelName());
System.out.println(v5.getViews());
System.out.println(v5.getLikes());
System.out.println(v5.getUploadDate());
System.out.println(v5.getIsMonetized());
System.out.println();

}
}