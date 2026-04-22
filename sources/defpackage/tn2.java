package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tn2 {
    public static final tn2 a;
    public static final tn2 b;
    public static final tn2 c;
    public static final tn2 d;
    public static final /* synthetic */ tn2[] e;

    static {
        tn2 tn2Var = new tn2("OFF_SCREEN", 0);
        a = tn2Var;
        tn2 tn2Var2 = new tn2("ON_SCREEN", 1);
        b = tn2Var2;
        tn2 tn2Var3 = new tn2("ANIMATING_ON_SCREEN", 2);
        c = tn2Var3;
        tn2 tn2Var4 = new tn2("ANIMATING_OFF_SCREEN", 3);
        d = tn2Var4;
        e = new tn2[]{tn2Var, tn2Var2, tn2Var3, tn2Var4};
    }

    public static tn2 valueOf(String str) {
        return (tn2) Enum.valueOf(tn2.class, str);
    }

    public static tn2[] values() {
        return (tn2[]) e.clone();
    }
}
