package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou2 {
    public static final ou2 a;
    public static final ou2 b;
    public static final ou2 c;
    public static final ou2 d;
    public static final /* synthetic */ ou2[] e;

    static {
        ou2 ou2Var = new ou2("UNKNOWN", 0);
        a = ou2Var;
        ou2 ou2Var2 = new ou2("ESTIMATED", 1);
        b = ou2Var2;
        ou2 ou2Var3 = new ou2("PUBLISHER_PROVIDED", 2);
        c = ou2Var3;
        ou2 ou2Var4 = new ou2("PRECISE", 3);
        d = ou2Var4;
        e = new ou2[]{ou2Var, ou2Var2, ou2Var3, ou2Var4};
    }

    public static ou2[] values() {
        return (ou2[]) e.clone();
    }
}
