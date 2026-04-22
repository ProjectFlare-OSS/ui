package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j53 {
    public static final j53 a;
    public static final j53 b;
    public static final j53 c;
    public static final /* synthetic */ j53[] d;

    static {
        j53 j53Var = new j53("AUTOMATIC", 0);
        a = j53Var;
        j53 j53Var2 = new j53("HARDWARE", 1);
        b = j53Var2;
        j53 j53Var3 = new j53("SOFTWARE", 2);
        c = j53Var3;
        d = new j53[]{j53Var, j53Var2, j53Var3};
    }

    public static j53 valueOf(String str) {
        return (j53) Enum.valueOf(j53.class, str);
    }

    public static j53[] values() {
        return (j53[]) d.clone();
    }
}
