package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class da implements lo4 {
    public static final da a = new da();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        ea eaVar;
        switch (i) {
            case 0:
                eaVar = ea.DEBUGGER_STATE_UNSPECIFIED;
                break;
            case 1:
                eaVar = ea.DEBUGGER_STATE_NOT_INSTALLED;
                break;
            case 2:
                eaVar = ea.DEBUGGER_STATE_INSTALLED;
                break;
            case 3:
                eaVar = ea.DEBUGGER_STATE_ACTIVE;
                break;
            case 4:
                eaVar = ea.DEBUGGER_STATE_ENVVAR;
                break;
            case 5:
                eaVar = ea.DEBUGGER_STATE_MACHPORT;
                break;
            case 6:
                eaVar = ea.DEBUGGER_STATE_ENVVAR_MACHPORT;
                break;
            default:
                eaVar = null;
                break;
        }
        return eaVar != null;
    }
}
