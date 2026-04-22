package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl2 {
    public static final hl2 a;
    public static final hl2 b;
    public static final /* synthetic */ hl2[] c;

    static {
        hl2 hl2Var = new hl2("HORIZONTAL", 0);
        a = hl2Var;
        hl2 hl2Var2 = new hl2("VERTICAL", 1);
        b = hl2Var2;
        c = new hl2[]{hl2Var, hl2Var2};
    }

    public static hl2 valueOf(String str) {
        return (hl2) Enum.valueOf(hl2.class, str);
    }

    public static hl2[] values() {
        return (hl2[]) c.clone();
    }
}
