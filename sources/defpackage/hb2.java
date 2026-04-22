package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hb2 {
    public static final hb2 a;
    public static final /* synthetic */ hb2[] b;

    static {
        hb2 hb2Var = new hb2("Rect", 0);
        a = hb2Var;
        b = new hb2[]{hb2Var, new hb2("RoundRect", 1), new hb2("Oval", 2)};
    }

    public static hb2 valueOf(String str) {
        return (hb2) Enum.valueOf(hb2.class, str);
    }

    public static hb2[] values() {
        return (hb2[]) b.clone();
    }
}
