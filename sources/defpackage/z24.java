package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z24 {
    public static final z24 a;
    public static final z24 b;
    public static final z24 c;
    public static final /* synthetic */ z24[] d;

    static {
        z24 z24Var = new z24("ContinueTraversal", 0);
        a = z24Var;
        z24 z24Var2 = new z24("SkipSubtreeAndContinueTraversal", 1);
        b = z24Var2;
        z24 z24Var3 = new z24("CancelTraversal", 2);
        c = z24Var3;
        d = new z24[]{z24Var, z24Var2, z24Var3};
    }

    public static z24 valueOf(String str) {
        return (z24) Enum.valueOf(z24.class, str);
    }

    public static z24[] values() {
        return (z24[]) d.clone();
    }
}
