package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x02 {
    public static final x02 a;
    public static final x02 b;
    public static final x02 c;
    public static final /* synthetic */ x02[] d;

    static {
        x02 x02Var = new x02("IsPlacedInLookahead", 0);
        a = x02Var;
        x02 x02Var2 = new x02("IsPlacedInApproach", 1);
        b = x02Var2;
        x02 x02Var3 = new x02("IsNotPlaced", 2);
        c = x02Var3;
        d = new x02[]{x02Var, x02Var2, x02Var3};
    }

    public static x02 valueOf(String str) {
        return (x02) Enum.valueOf(x02.class, str);
    }

    public static x02[] values() {
        return (x02[]) d.clone();
    }
}
