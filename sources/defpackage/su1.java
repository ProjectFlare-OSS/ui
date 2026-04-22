package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su1 {
    public static final su1 a;
    public static final su1 b;
    public static final /* synthetic */ su1[] c;

    /* JADX INFO: Fake field, exist only in values array */
    su1 EF0;

    static {
        su1 su1Var = new su1("SYNCHRONIZED", 0);
        su1 su1Var2 = new su1("PUBLICATION", 1);
        a = su1Var2;
        su1 su1Var3 = new su1("NONE", 2);
        b = su1Var3;
        c = new su1[]{su1Var, su1Var2, su1Var3};
    }

    public static su1 valueOf(String str) {
        return (su1) Enum.valueOf(su1.class, str);
    }

    public static su1[] values() {
        return (su1[]) c.clone();
    }
}
