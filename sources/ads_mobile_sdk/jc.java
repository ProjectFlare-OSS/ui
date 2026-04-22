package ads_mobile_sdk;

import defpackage.wx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
abstract class jc {
    private static boolean a;
    static boolean b;
    private static final Class<?> c;
    private static final boolean d;

    static {
        c = a ? wx4.class : a("libcore.io.Memory");
        d = (a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean b() {
        if (a) {
            return true;
        }
        return (c == null || d) ? false : true;
    }

    public static Class<?> a() {
        return c;
    }
}
