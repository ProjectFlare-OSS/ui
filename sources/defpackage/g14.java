package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g14 extends i14 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g14(TopicsManager topicsManager, int i) {
        super(topicsManager);
        this.b = i;
    }

    @Override // defpackage.i14
    public GetTopicsRequest a(ta1 ta1Var) {
        switch (this.b) {
            case 0:
                ta1Var.getClass();
                GetTopicsRequest getTopicsRequestBuild = wf.g().setAdsSdkName("com.google.android.libraries.ads.mobile.sdk").setShouldRecordObservation(ta1Var.a).build();
                getTopicsRequestBuild.getClass();
                return getTopicsRequestBuild;
            case 1:
                ta1Var.getClass();
                GetTopicsRequest getTopicsRequestBuild2 = wf.g().setAdsSdkName("com.google.android.libraries.ads.mobile.sdk").setShouldRecordObservation(ta1Var.a).build();
                getTopicsRequestBuild2.getClass();
                return getTopicsRequestBuild2;
            case 2:
                ta1Var.getClass();
                GetTopicsRequest getTopicsRequestBuild3 = wf.g().setAdsSdkName("com.google.android.libraries.ads.mobile.sdk").setShouldRecordObservation(ta1Var.a).build();
                getTopicsRequestBuild3.getClass();
                return getTopicsRequestBuild3;
            case 3:
            default:
                return super.a(ta1Var);
            case 4:
                ta1Var.getClass();
                GetTopicsRequest getTopicsRequestBuild4 = wf.g().setAdsSdkName("com.google.android.libraries.ads.mobile.sdk").setShouldRecordObservation(ta1Var.a).build();
                getTopicsRequestBuild4.getClass();
                return getTopicsRequestBuild4;
        }
    }

    @Override // defpackage.i14
    public ua1 b(GetTopicsResponse getTopicsResponse) {
        switch (this.b) {
            case 0:
                getTopicsResponse.getClass();
                return k85.e(getTopicsResponse);
            case 1:
            default:
                return super.b(getTopicsResponse);
            case 2:
                getTopicsResponse.getClass();
                return k85.e(getTopicsResponse);
        }
    }
}
