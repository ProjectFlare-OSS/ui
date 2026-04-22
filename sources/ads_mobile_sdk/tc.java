package ads_mobile_sdk;

import defpackage.a74;
import defpackage.eu4;
import defpackage.gs4;
import defpackage.yu4;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tc extends ro0 {
    private static final tc DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    private xe1 logs_ = xe1.a();

    static {
        tc tcVar = new tc();
        DEFAULT_INSTANCE = tcVar;
        ro0.a(tc.class, tcVar);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"logs_", yu4.a});
        }
        if (iD == 3) {
            return new tc();
        }
        if (iD == 4) {
            return new eu4(DEFAULT_INSTANCE);
        }
        if (iD == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iD != 6) {
            throw null;
        }
        gs4 gs4Var = PARSER;
        if (gs4Var != null) {
            return gs4Var;
        }
        synchronized (tc.class) {
            try {
                qo0Var = PARSER;
                if (qo0Var == null) {
                    qo0Var = new qo0(DEFAULT_INSTANCE);
                    PARSER = qo0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qo0Var;
    }

    public final Map p() {
        return Collections.unmodifiableMap(this.logs_);
    }

    public final xe1 q() {
        xe1 xe1Var = this.logs_;
        if (!xe1Var.a) {
            this.logs_ = xe1Var.b();
        }
        return this.logs_;
    }

    public static tc o() {
        return DEFAULT_INSTANCE;
    }

    public static tc a(InputStream inputStream) {
        return (tc) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
