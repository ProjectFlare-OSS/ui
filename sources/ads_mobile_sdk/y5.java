package ads_mobile_sdk;

import defpackage.kn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum y5 implements kn4 {
    ADSHIELD_VERSION_UNSPECIFIED(0),
    ADSHIELD_VERSION_1(1),
    ADSHIELD_VERSION_2(2),
    ADSHIELD_VERSION_3(3);

    public final int a;

    y5(int i) {
        this.a = i;
    }

    public static y5 a(int i) {
        if (i == 0) {
            return ADSHIELD_VERSION_UNSPECIFIED;
        }
        if (i == 1) {
            return ADSHIELD_VERSION_1;
        }
        if (i == 2) {
            return ADSHIELD_VERSION_2;
        }
        if (i != 3) {
            return null;
        }
        return ADSHIELD_VERSION_3;
    }

    @Override // defpackage.kn4
    public final int getNumber() {
        return this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + y5.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.a + " name=" + name() + '>';
    }
}
