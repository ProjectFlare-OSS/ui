package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su {
    public static final ExecutorService e = Executors.newCachedThreadPool();
    public final WeakReference a;
    public final ru b;
    public final Bitmap c;
    public final ly2 d;

    public su(Context context, Bitmap bitmap, ru ruVar, ly2 ly2Var) {
        this.b = ruVar;
        this.d = ly2Var;
        this.a = new WeakReference(context);
        this.c = bitmap;
    }
}
