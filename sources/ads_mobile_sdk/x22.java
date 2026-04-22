package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import defpackage.yc2;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x22 extends defpackage.ge0 {
    public PerAdNativeJavscriptEngineJsContext a;
    public String b;
    public yi4 c;
    public yc2 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ PerAdNativeJavscriptEngineJsContext f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x22(PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = perAdNativeJavscriptEngineJsContext;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((String) null, (yi4) null, this);
    }
}
