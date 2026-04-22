package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah2 {
    public static final ah2 a;
    public static final ah2 b;
    public static final ah2 c;
    public static final /* synthetic */ ah2[] d;

    static {
        ah2 ah2Var = new ah2("NO_OP", 0);
        a = ah2Var;
        ah2 ah2Var2 = new ah2("ADD", 1);
        b = ah2Var2;
        ah2 ah2Var3 = new ah2("REMOVE", 2);
        c = ah2Var3;
        d = new ah2[]{ah2Var, ah2Var2, ah2Var3};
    }

    public static ah2 valueOf(String str) {
        return (ah2) Enum.valueOf(ah2.class, str);
    }

    public static ah2[] values() {
        return (ah2[]) d.clone();
    }
}
