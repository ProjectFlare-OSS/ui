package ads_mobile_sdk;

import defpackage.jr4;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qm {
    public final jr4 a;

    public qm(jr4 jr4Var) {
        this.a = jr4Var;
    }

    public final void a(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        jr4 jr4Var = this.a;
        jr4Var.b();
        om omVar = (om) jr4Var.b;
        xe1 xe1Var = omVar.serverParameters_;
        if (!xe1Var.a) {
            omVar.serverParameters_ = xe1Var.b();
        }
        omVar.serverParameters_.putAll(linkedHashMap);
    }

    public final void b(String str) {
        str.getClass();
        jr4 jr4Var = this.a;
        jr4Var.b();
        om omVar = (om) jr4Var.b;
        omVar.getClass();
        omVar.bitField0_ |= 8;
        omVar.platform_ = str;
    }

    public final void b(boolean z) {
        jr4 jr4Var = this.a;
        jr4Var.b();
        om omVar = (om) jr4Var.b;
        omVar.bitField0_ |= 2;
        omVar.shouldGatherSignals_ = z;
    }

    public final sf0 b() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((om) this.a.b).serverParameters_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final /* synthetic */ om a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (om) ro0VarA;
    }

    public final void a(String str) {
        str.getClass();
        jr4 jr4Var = this.a;
        jr4Var.b();
        om omVar = (om) jr4Var.b;
        omVar.getClass();
        omVar.bitField0_ |= 1;
        omVar.adapterClassName_ = str;
    }

    public final void a(boolean z) {
        jr4 jr4Var = this.a;
        jr4Var.b();
        om omVar = (om) jr4Var.b;
        omVar.bitField0_ |= 4;
        omVar.shouldCollectSignalsOnFullApp_ = z;
    }
}
