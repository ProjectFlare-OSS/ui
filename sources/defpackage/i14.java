package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i14 {
    public final TopicsManager a;

    public i14(TopicsManager topicsManager) {
        topicsManager.getClass();
        this.a = topicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(defpackage.i14 r4, defpackage.ta1 r5, defpackage.ee0<? super defpackage.ua1> r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.h14
            if (r0 == 0) goto L13
            r0 = r6
            h14 r0 = (defpackage.h14) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            h14 r0 = new h14
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.u
            int r1 = r0.w
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            i14 r4 = r0.t
            defpackage.wx4.L(r6)
            goto L5d
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.a(r5)
            r0.t = r4
            r0.w = r2
            rz r6 = new rz
            ee0 r0 = defpackage.y25.t(r0)
            r6.<init>(r2, r0)
            r6.t()
            android.adservices.topics.TopicsManager r0 = r4.a
            ml r1 = new ml
            r1.<init>(r2)
            he0 r2 = new he0
            r2.<init>(r6)
            defpackage.ch1.s(r0, r5, r1, r2)
            java.lang.Object r6 = r6.s()
            lf0 r5 = defpackage.lf0.a
            if (r6 != r5) goto L5d
            return r5
        L5d:
            android.adservices.topics.GetTopicsResponse r5 = defpackage.ch1.g(r6)
            ua1 r4 = r4.b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i14.d(i14, ta1, ee0):java.lang.Object");
    }

    public GetTopicsRequest a(ta1 ta1Var) {
        ta1Var.getClass();
        GetTopicsRequest getTopicsRequestBuild = wf.g().setAdsSdkName("com.google.android.libraries.ads.mobile.sdk").build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }

    public ua1 b(GetTopicsResponse getTopicsResponse) {
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = getTopicsResponse.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicK = wf.k(it.next());
            arrayList.add(new f14(topicK.getTopicId(), topicK.getTaxonomyVersion(), topicK.getModelVersion()));
        }
        return new ua1(arrayList, cw0.a);
    }

    public Object c(ta1 ta1Var, ee0<? super ua1> ee0Var) {
        return d(this, ta1Var, ee0Var);
    }
}
