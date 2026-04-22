package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import defpackage.lw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class km1 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public lw4 c;
    public PerAdNativeJavscriptEngineJsContext d;
    public t32 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ lm1 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km1(lm1 lm1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = lm1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a((defpackage.fq1) null, (lw4) null, (PerAdNativeJavscriptEngineJsContext) null, this);
    }
}
