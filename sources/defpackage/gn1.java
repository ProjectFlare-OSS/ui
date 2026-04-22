package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gn1 {
    public static final gn1 a;
    public static final gn1 b;
    public static final gn1 c;
    public static final gn1 d;
    public static final /* synthetic */ gn1[] e;

    static {
        gn1 gn1Var = new gn1("LookaheadMeasurement", 0);
        a = gn1Var;
        gn1 gn1Var2 = new gn1("LookaheadPlacement", 1);
        b = gn1Var2;
        gn1 gn1Var3 = new gn1("Measurement", 2);
        c = gn1Var3;
        gn1 gn1Var4 = new gn1("Placement", 3);
        d = gn1Var4;
        e = new gn1[]{gn1Var, gn1Var2, gn1Var3, gn1Var4};
    }

    public static gn1 valueOf(String str) {
        return (gn1) Enum.valueOf(gn1.class, str);
    }

    public static gn1[] values() {
        return (gn1[]) e.clone();
    }
}
