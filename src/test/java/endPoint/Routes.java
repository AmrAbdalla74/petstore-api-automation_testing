package endPoint;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Routes {

    private static final Properties props = loadProperties();

    private static Properties loadProperties() {
        Properties p = new Properties();
        try (InputStream in = Routes.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties not found in classpath");
            }
            p.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
        return p;
    }

    public static final String base_url = System.getProperty("base_url", props.getProperty("base_url"));
//    user
    public static final String user_post_url   = base_url + props.getProperty("user_path");
    public static final String user_get_url    = base_url + props.getProperty("user_by_name_path");
    public static final String user_update_url = base_url + props.getProperty("user_by_name_path");
    public static final String user_delete_url = base_url + props.getProperty("user_by_name_path");

//    pet
    public static final String pet_post_url          = base_url + props.getProperty("pet_path");
    public static final String pet_get_url           = base_url + props.getProperty("pet_by_id_path");
    public static final String pet_put_url           = base_url + props.getProperty("pet_path");
    public static final String pet_delete_url        = base_url + props.getProperty("pet_by_id_path");
    public static final String pet_get_by_status_url = base_url + props.getProperty("pet_by_status_path");
    public static final String pet_upload_image_url  = base_url + props.getProperty("pet_by_upload_image_path");

//    store
    public static final String store_post_url      = base_url + props.getProperty("store_path");
    public static final String store_get_url       = base_url + props.getProperty("store_by_id_path");
    public static final String store_delete_url    = base_url + props.getProperty("store_by_id_path");
    public static final String store_inventory_url = base_url + props.getProperty("all_store_path");
}
