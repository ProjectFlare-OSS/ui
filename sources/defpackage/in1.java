package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class in1 {
    public static final in1 a;
    public static final in1 b;
    public static final in1 c;
    public static final in1 d;
    public static final /* synthetic */ in1[] e;

    static {
        in1 in1Var = new in1("IGNORED", 0);
        a = in1Var;
        in1 in1Var2 = new in1("SCHEDULED", 1);
        b = in1Var2;
        in1 in1Var3 = new in1("DEFERRED", 2);
        c = in1Var3;
        in1 in1Var4 = new in1("IMMINENT", 3);
        d = in1Var4;
        e = new in1[]{in1Var, in1Var2, in1Var3, in1Var4};
    }

    public static in1 valueOf(String str) {
        return (in1) Enum.valueOf(in1.class, str);
    }

    public static in1[] values() {
        return (in1[]) e.clone();
    }
}
