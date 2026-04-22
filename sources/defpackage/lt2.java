package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lt2 {
    public static final lt2 a;
    public static final lt2 b;
    public static final lt2 c;
    public static final /* synthetic */ lt2[] d;

    static {
        lt2 lt2Var = new lt2("Initial", 0);
        a = lt2Var;
        lt2 lt2Var2 = new lt2("Main", 1);
        b = lt2Var2;
        lt2 lt2Var3 = new lt2("Final", 2);
        c = lt2Var3;
        d = new lt2[]{lt2Var, lt2Var2, lt2Var3};
    }

    public static lt2 valueOf(String str) {
        return (lt2) Enum.valueOf(lt2.class, str);
    }

    public static lt2[] values() {
        return (lt2[]) d.clone();
    }
}
