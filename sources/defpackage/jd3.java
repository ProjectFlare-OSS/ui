package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jd3 {
    public static final jd3 a;
    public static final jd3 b;
    public static final jd3 c;
    public static final /* synthetic */ jd3[] d;

    static {
        jd3 jd3Var = new jd3("NETWORK_UNMETERED", 0);
        a = jd3Var;
        jd3 jd3Var2 = new jd3("DEVICE_IDLE", 1);
        b = jd3Var2;
        jd3 jd3Var3 = new jd3("DEVICE_CHARGING", 2);
        c = jd3Var3;
        d = new jd3[]{jd3Var, jd3Var2, jd3Var3};
    }

    public static jd3 valueOf(String str) {
        return (jd3) Enum.valueOf(jd3.class, str);
    }

    public static jd3[] values() {
        return (jd3[]) d.clone();
    }
}
