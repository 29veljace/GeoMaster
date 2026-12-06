package util;

import javafx.scene.image.Image;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class ImageCache {

    private static final Map<String, Image> CACHE = new HashMap<>();

    private ImageCache() {}

    public static Image get(String path) {
        if (path == null) {
            throw new IllegalStateException("Image path is null");
        }
        return CACHE.computeIfAbsent(path, ImageCache::load);
    }

    private static Image load(String path) {
        URL url = ImageCache.class.getResource("/" + path);
        if (url == null) {
            throw new IllegalStateException("Image missing: path=" + path);
        }
        return new Image(url.toExternalForm());
    }
}