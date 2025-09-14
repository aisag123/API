public class App {
    public static void main(String[] args) throws Exception {
        String apiKey = "d891259acd0f672e16a5ed5fe77df51c";
        String urlString = "https://v3.football.api-sports.io/status"; // Example endpoint

    java.net.URI uri = java.net.URI.create(urlString);
    java.net.URL url = java.net.URL.of(uri, null);
        java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("x-apisports-key", apiKey);

        int responseCode = conn.getResponseCode();
        System.out.println("Response Code: " + responseCode);

        java.io.BufferedReader in = new java.io.BufferedReader(
            new java.io.InputStreamReader(conn.getInputStream())
        );
        String inputLine;
        StringBuilder response = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        System.out.println("Response: " + response.toString());
    }
}
