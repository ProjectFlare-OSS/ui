package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gm5 {
    public static final xl a = new xl(0);

    public static synchronized Uri a() {
        xl xlVar = a;
        Uri uri = (Uri) xlVar.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        xlVar.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
