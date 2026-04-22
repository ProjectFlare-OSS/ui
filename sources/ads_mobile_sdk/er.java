package ads_mobile_sdk;

import defpackage.kn4;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum er implements kn4 {
    /* JADX INFO: Fake field, exist only in values array */
    HYPERACTIVE_BUCKET(0),
    /* JADX INFO: Fake field, exist only in values array */
    REAL_USER_MONITORING(1),
    /* JADX INFO: Fake field, exist only in values array */
    ADSENSE(2),
    /* JADX INFO: Fake field, exist only in values array */
    GPT_PROD_IMPL_CONTEXT(4),
    /* JADX INFO: Fake field, exist only in values array */
    GENOTYPE_OBSERVER(6),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_AGE(7),
    /* JADX INFO: Fake field, exist only in values array */
    UNITY_GMA_SDK(8),
    /* JADX INFO: Fake field, exist only in values array */
    GENERATE_BID_LOSS(9),
    /* JADX INFO: Fake field, exist only in values array */
    SCORE_ADS(10),
    /* JADX INFO: Fake field, exist only in values array */
    GPT_LOADER(11),
    /* JADX INFO: Fake field, exist only in values array */
    GPT_LOADER_FOR_NON_GPT_TESTS(18),
    GMA_SDK(12),
    /* JADX INFO: Fake field, exist only in values array */
    GPT_PUB_CONSOLE(14),
    ADSHIELD(15),
    /* JADX INFO: Fake field, exist only in values array */
    IMA(16),
    /* JADX INFO: Fake field, exist only in values array */
    HYPERACTIVE_BUCKET(17),
    /* JADX INFO: Fake field, exist only in values array */
    REAL_USER_MONITORING(19),
    /* JADX INFO: Fake field, exist only in values array */
    HYPERACTIVE_BUCKET(20),
    /* JADX INFO: Fake field, exist only in values array */
    UNITY_GMA_SDK(21),
    UNRECOGNIZED(-1);

    public final int a;

    er(int i) {
        this.a = i;
    }

    @Override // defpackage.kn4
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        xw.l("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(er.class.getName());
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this != UNRECOGNIZED) {
            sb.append(" number=");
            sb.append(getNumber());
        }
        sb.append(" name=");
        sb.append(name());
        sb.append('>');
        return sb.toString();
    }
}
