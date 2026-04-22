package defpackage;

import android.net.Uri;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hm5 {
    public static final Object g = new Object();
    public static volatile xk5 h;
    public static final AtomicInteger i;
    public final gv a;
    public final String b;
    public final Object c;
    public volatile int d = -1;
    public volatile Object e;
    public final /* synthetic */ int f;

    static {
        new AtomicReference();
        i = new AtomicInteger();
    }

    public /* synthetic */ hm5(gv gvVar, String str, Object obj, int i2) {
        this.f = i2;
        if (((Uri) gvVar.c) == null) {
            xw.l("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = gvVar;
        this.b = str;
        this.c = obj;
    }

    public final Object a(Object obj) {
        int i2 = this.f;
        String str = this.b;
        switch (i2) {
            case 0:
                if (obj instanceof Long) {
                    return (Long) obj;
                }
                if (obj instanceof String) {
                    try {
                        return Long.valueOf(Long.parseLong((String) obj));
                    } catch (NumberFormatException unused) {
                    }
                }
                String string = obj.toString();
                StringBuilder sb = new StringBuilder(str.length() + 25 + string.length());
                sb.append("Invalid long value for ");
                sb.append(str);
                sb.append(": ");
                sb.append(string);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            case 1:
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (kk5.b.matcher(str2).matches()) {
                        return Boolean.TRUE;
                    }
                    if (kk5.c.matcher(str2).matches()) {
                        return Boolean.FALSE;
                    }
                }
                String string2 = obj.toString();
                StringBuilder sb2 = new StringBuilder(str.length() + 28 + string2.length());
                sb2.append("Invalid boolean value for ");
                sb2.append(str);
                sb2.append(": ");
                sb2.append(string2);
                Log.e("PhenotypeFlag", sb2.toString());
                return null;
            case 2:
                if (obj instanceof Double) {
                    return (Double) obj;
                }
                if (obj instanceof Float) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (obj instanceof String) {
                    try {
                        return Double.valueOf(Double.parseDouble((String) obj));
                    } catch (NumberFormatException unused2) {
                    }
                }
                String string3 = obj.toString();
                StringBuilder sb3 = new StringBuilder(str.length() + 27 + string3.length());
                sb3.append("Invalid double value for ");
                sb3.append(str);
                sb3.append(": ");
                sb3.append(string3);
                Log.e("PhenotypeFlag", sb3.toString());
                return null;
            default:
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[PHI: r2
      0x0058: PHI (r2v1 dl2) = (r2v0 dl2), (r2v5 dl2), (r2v5 dl2) binds: [B:8:0x0014, B:10:0x0022, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0034, B:17:0x0048, B:24:0x005e, B:26:0x006b, B:28:0x0073, B:31:0x0083, B:33:0x0091, B:45:0x00b6, B:48:0x00be, B:49:0x00c1, B:50:0x00c5, B:37:0x009a, B:39:0x009e, B:41:0x00ac, B:43:0x00b2, B:51:0x00ca, B:52:0x00cc, B:14:0x0041, B:53:0x00cd), top: B:59:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0034, B:17:0x0048, B:24:0x005e, B:26:0x006b, B:28:0x0073, B:31:0x0083, B:33:0x0091, B:45:0x00b6, B:48:0x00be, B:49:0x00c1, B:50:0x00c5, B:37:0x009a, B:39:0x009e, B:41:0x00ac, B:43:0x00b2, B:51:0x00ca, B:52:0x00cc, B:14:0x0041, B:53:0x00cd), top: B:59:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b() {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm5.b():java.lang.Object");
    }
}
