package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xs3 {
    public static final xs3 a;
    public static final xs3 b;
    public static final xs3 c;
    public static final /* synthetic */ xs3[] d;

    static {
        xs3 xs3Var = new xs3("FREE", 0);
        a = xs3Var;
        xs3 xs3Var2 = new xs3("VIDEO_AD", 1);
        b = xs3Var2;
        xs3 xs3Var3 = new xs3("PURCHASE", 2);
        c = xs3Var3;
        d = new xs3[]{xs3Var, xs3Var2, xs3Var3};
    }

    public static xs3 valueOf(String str) {
        return (xs3) Enum.valueOf(xs3.class, str);
    }

    public static xs3[] values() {
        return (xs3[]) d.clone();
    }
}
