package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nv5 {
    public static final hm5 a;
    public static final hm5 b;
    public static final hm5 c;
    public static final hm5 d;
    public static final hm5 e;
    public static final hm5 f;

    static {
        gv gvVar = new gv(gm5.a(), true, true);
        a = gvVar.l("measurement.test.boolean_flag", false);
        b = gvVar.k(-1L, "measurement.test.cached_long_flag");
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = hm5.g;
        c = new hm5(gvVar, "measurement.test.double_flag", dValueOf, 2);
        d = gvVar.k(-2L, "measurement.test.int_flag");
        e = gvVar.k(-1L, "measurement.test.long_flag");
        f = gvVar.m("measurement.test.string_flag", "---");
    }
}
