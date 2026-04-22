package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 {
    public static final ut1 a;
    public static final ut1 b;
    public static final /* synthetic */ ut1[] c;

    static {
        ut1 ut1Var = new ut1("Ltr", 0);
        a = ut1Var;
        ut1 ut1Var2 = new ut1("Rtl", 1);
        b = ut1Var2;
        c = new ut1[]{ut1Var, ut1Var2};
    }

    public static ut1 valueOf(String str) {
        return (ut1) Enum.valueOf(ut1.class, str);
    }

    public static ut1[] values() {
        return (ut1[]) c.clone();
    }
}
