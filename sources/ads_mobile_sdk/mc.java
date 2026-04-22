package ads_mobile_sdk;

import defpackage.kn4;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum mc implements kn4 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(0),
    ON_CREATE(1),
    ON_RESTART(2),
    ON_START(3),
    ON_RESUME(4),
    ON_USER_LEAVE_HINT(5),
    ON_PAUSE(6),
    ON_STOP(7),
    ON_DESTROY(8),
    UNRECOGNIZED(-1);

    public final int a;

    mc(int i) {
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
        sb.append(mc.class.getName());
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
