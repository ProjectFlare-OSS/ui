package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ki1 {
    public static final ki1 a;
    public static final ki1 b;
    public static final ki1 c;
    public static final /* synthetic */ ki1[] d;

    static {
        ki1 ki1Var = new ki1("PREMIUM", 0);
        a = ki1Var;
        ki1 ki1Var2 = new ki1("REWARDED_AD", 1);
        b = ki1Var2;
        ki1 ki1Var3 = new ki1("NONE", 2);
        c = ki1Var3;
        d = new ki1[]{ki1Var, ki1Var2, ki1Var3};
    }

    public static ki1 valueOf(String str) {
        return (ki1) Enum.valueOf(ki1.class, str);
    }

    public static ki1[] values() {
        return (ki1[]) d.clone();
    }
}
