package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w03 {
    public final pq4 a;

    public w03(pq4 pq4Var) {
        this.a = pq4Var;
    }

    public final void a(String str) {
        str.getClass();
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.getClass();
        qnVar.bitField0_ |= 1;
        qnVar.adapterClassName_ = str;
    }

    public final void b(String str) {
        str.getClass();
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.getClass();
        qnVar.bitField0_ |= 2;
        qnVar.buyerGeneratedRequestData_ = str;
    }

    public final void a(int i) {
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        qnVar.adapterBehaviorBitmap_ = i;
    }

    public final String b() {
        String str = ((qn) this.a.b).adapterClassName_;
        str.getClass();
        return str;
    }

    public final void b(pn pnVar) {
        pnVar.getClass();
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.getClass();
        qnVar.sdkVersion_ = pnVar;
        qnVar.bitField0_ |= 4;
    }

    public final /* synthetic */ qn a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (qn) ro0VarA;
    }

    public final void a(pn pnVar) {
        pnVar.getClass();
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.getClass();
        qnVar.adapterVersion_ = pnVar;
        qnVar.bitField0_ |= 8;
    }

    public final void a(nn nnVar) {
        nnVar.getClass();
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.getClass();
        qnVar.error_ = nnVar;
        qnVar.bitField0_ |= 32;
    }

    public final void a(long j) {
        pq4 pq4Var = this.a;
        pq4Var.b();
        qn qnVar = (qn) pq4Var.b;
        qnVar.bitField0_ |= 64;
        qnVar.latencyMs_ = j;
    }
}
