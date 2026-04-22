package defpackage;

import ads_mobile_sdk.xe1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y15 implements wy4 {
    public static xe1 a(Object obj, Object obj2) {
        xe1 xe1VarB = (xe1) obj;
        xe1 xe1Var = (xe1) obj2;
        if (xe1Var.isEmpty()) {
            return xe1VarB;
        }
        if (!xe1VarB.a) {
            xe1VarB = xe1VarB.b();
        }
        if (!xe1VarB.a) {
            ki4.r();
            return null;
        }
        if (!xe1Var.isEmpty()) {
            xe1VarB.putAll(xe1Var);
        }
        return xe1VarB;
    }
}
