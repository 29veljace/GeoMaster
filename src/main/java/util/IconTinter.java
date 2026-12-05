package util;

import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public final class IconTinter {
    public static final Color DEFAULT_COLOR = Color.web("#2ecc71");
    public static final Color DEFAULT_MAP_COLOR = Color.WHITE;

    private IconTinter() {
    }

    public static void apply(ImageView imageView, Color targetColor) {
        ColorInput colorInput = new ColorInput();
        colorInput.setPaint(targetColor);
        colorInput.widthProperty().bind(imageView.fitWidthProperty());
        colorInput.heightProperty().bind(imageView.fitHeightProperty());
        imageView.setEffect(new Blend(BlendMode.SRC_ATOP, null, colorInput));
    }
}