package ads_mobile_sdk;

import defpackage.as4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh0 {
    public static volatile oh0 a;
    public static volatile oh0 b;
    public static final oh0 c = new oh0();

    public static oh0 a() {
        oh0 oh0VarA;
        if (jc.b) {
            return c;
        }
        oh0 oh0Var = a;
        if (oh0Var != null) {
            return oh0Var;
        }
        synchronized (oh0.class) {
            try {
                oh0VarA = a;
                if (oh0VarA == null) {
                    oh0VarA = nh0.a("getEmptyRegistry");
                    if (oh0VarA == null) {
                        oh0VarA = c;
                    }
                    a = oh0VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oh0VarA;
    }

    public static oh0 b() {
        oh0 oh0VarA;
        oh0 oh0Var = b;
        if (oh0Var != null) {
            return oh0Var;
        }
        synchronized (oh0.class) {
            try {
                oh0 oh0Var2 = b;
                if (oh0Var2 != null) {
                    return oh0Var2;
                }
                if (jc.b) {
                    oh0VarA = as4.c();
                } else {
                    oh0VarA = nh0.a("loadGeneratedRegistry");
                    if (oh0VarA == null && (oh0VarA = as4.c()) == null && (oh0VarA = nh0.a("getEmptyRegistry")) == null) {
                        oh0VarA = c;
                    }
                }
                b = oh0VarA;
                return oh0VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
