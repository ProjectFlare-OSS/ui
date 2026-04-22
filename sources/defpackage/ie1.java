package defpackage;

import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ie1 {
    public static /* synthetic */ RenderNode A() {
        return new RenderNode("OffscreenLayer.shadow");
    }

    public static /* synthetic */ FontFamily.Builder B(Font font) {
        return new FontFamily.Builder(font);
    }

    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ RenderNode e() {
        return new RenderNode("OffscreenLayer.main");
    }

    public static /* synthetic */ Typeface.CustomFallbackBuilder f(FontFamily fontFamily) {
        return new Typeface.CustomFallbackBuilder(fontFamily);
    }

    public static /* synthetic */ FontFamily.Builder k(Font font) {
        return new FontFamily.Builder(font);
    }

    public static /* synthetic */ WindowInsets.Builder m() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ void q() {
    }
}
