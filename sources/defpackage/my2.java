package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class my2 {
    public static final my2 a;
    public static final /* synthetic */ my2[] b;

    static {
        my2 my2Var = new my2("DEFAULT", 0);
        a = my2Var;
        b = new my2[]{my2Var, new my2("SIGNED", 1), new my2("FIXED", 2)};
    }

    public static my2 valueOf(String str) {
        return (my2) Enum.valueOf(my2.class, str);
    }

    public static my2[] values() {
        return (my2[]) b.clone();
    }
}
