package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gi0 {
    public static final gi0 a;
    public static final gi0 b;
    public static final gi0 c;
    public static final gi0 d;
    public static final /* synthetic */ gi0[] e;

    static {
        gi0 gi0Var = new gi0("SLIDE_FADE", 0);
        a = gi0Var;
        gi0 gi0Var2 = new gi0("SLIDE_SCALE", 1);
        b = gi0Var2;
        gi0 gi0Var3 = new gi0("SLIDE_BOUNCE", 2);
        c = gi0Var3;
        gi0 gi0Var4 = new gi0("SLIDE_SCALE_BOUNCE", 3);
        d = gi0Var4;
        e = new gi0[]{gi0Var, gi0Var2, gi0Var3, gi0Var4};
    }

    public static gi0 valueOf(String str) {
        return (gi0) Enum.valueOf(gi0.class, str);
    }

    public static gi0[] values() {
        return (gi0[]) e.clone();
    }
}
