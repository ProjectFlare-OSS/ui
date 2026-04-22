package defpackage;

import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ey2 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();
    public static final WeakHashMap c = new WeakHashMap();
    public static final dy2 d = new dy2(1);
    public static final dy2 e = new dy2(0);

    public static final void a(TextView textView) {
        textView.getClass();
        WeakHashMap weakHashMap = c;
        if (weakHashMap.containsKey(textView)) {
            hr0 hr0Var = (hr0) weakHashMap.get(textView);
            if (hr0Var != null) {
                q30 q30Var = hr0Var.a;
                q30Var.stop();
                q30Var.setCallback(null);
            }
            weakHashMap.remove(textView);
        }
    }
}
