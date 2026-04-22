package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.sr4;
import defpackage.tp4;
import defpackage.xs4;
import defpackage.yo4;
import defpackage.z14;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q8 extends ro0 {
    private static final q8 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    private static final tp4 allowedFormats_converter_ = new z14(7);
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private long adapterInitializationTimeoutMs_;
    private int allowedFormatsMemoizedSerializedSize;
    private yo4 allowedFormats_ = ro0.f();
    private sr4 allowedAdUnits_ = ro0.h();
    private sr4 allowedAdapterClasses_ = ro0.h();
    private sr4 excludedAdapterClasses_ = ro0.h();
    private sr4 initializedAdapterClasses_ = ro0.h();

    static {
        q8 q8Var = new q8();
        DEFAULT_INSTANCE = q8Var;
        ro0.a(q8.class, q8Var);
    }

    public static xs4 o() {
        return (xs4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0005\u0000\u0001\u0002\u0002,\u0003Ț\u0004Ț\u0005Ț\u0006Ț", new Object[]{"adapterInitializationTimeoutMs_", "allowedFormats_", "allowedAdUnits_", "allowedAdapterClasses_", "excludedAdapterClasses_", "initializedAdapterClasses_"});
        }
        if (iD == 3) {
            return new q8();
        }
        if (iD == 4) {
            return new xs4(DEFAULT_INSTANCE);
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
        synchronized (q8.class) {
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
}
