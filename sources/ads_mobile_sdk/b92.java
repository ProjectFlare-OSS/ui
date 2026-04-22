package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.lz4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b92 extends ro0 {
    private static final b92 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int architecture_;
    private int bitField0_;
    private Object metadata_;
    private int metadataCase_ = 0;
    private int activeExperimentIdsMemoizedSerializedSize = -1;
    private yo4 activeExperimentIds_ = ro0.f();

    static {
        b92 b92Var = new b92();
        DEFAULT_INSTANCE = b92Var;
        ro0.a(b92.class, b92Var);
    }

    public static lz4 t() {
        return (lz4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003᠌\u0000\u0004'", new Object[]{"metadata_", "metadataCase_", "bitField0_", c92.class, t02.class, "architecture_", vh.a, "activeExperimentIds_"});
        }
        if (iD == 3) {
            return new b92();
        }
        if (iD == 4) {
            return new lz4(DEFAULT_INSTANCE);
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
        synchronized (b92.class) {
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

    public final wh p() {
        wh whVarA = wh.a(this.architecture_);
        return whVarA == null ? wh.UNSUPPORTED : whVarA;
    }

    public final c92 r() {
        return this.metadataCase_ == 1 ? (c92) this.metadata_ : c92.p();
    }

    public final t02 s() {
        return this.metadataCase_ == 2 ? (t02) this.metadata_ : t02.o();
    }

    public static b92 q() {
        return DEFAULT_INSTANCE;
    }

    public final yo4 o() {
        return this.activeExperimentIds_;
    }

    public static b92 a(eo eoVar) {
        b92 b92Var = DEFAULT_INSTANCE;
        oh0 oh0VarA = oh0.a();
        ds dsVarE = eoVar.e();
        ro0 ro0VarA = ro0.a(b92Var, dsVarE, oh0VarA);
        dsVarE.a(0);
        return (b92) ro0.a(ro0.a(ro0VarA));
    }
}
