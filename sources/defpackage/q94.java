package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q94 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ud0 b(View view, ud0 ud0Var) {
        ContentInfo contentInfoF = ud0Var.a.f();
        Objects.requireNonNull(contentInfoF);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoF ? ud0Var : new ud0(new wa1(contentInfoPerformReceiveContent));
    }
}
