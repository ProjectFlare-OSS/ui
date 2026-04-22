package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperColorOs6;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperFire;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperParanoid;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tc4 implements WebMessageListenerBoundaryInterface, WebViewStartUpCallbackBoundaryInterface, rm3, er, si2, o5, wf5, xq5, nf5, sw5 {
    public final /* synthetic */ int a;
    public final Object b;

    public tc4(v15 v15Var, la5 la5Var) {
        this.a = 7;
        this.b = la5Var;
        Objects.requireNonNull(v15Var);
    }

    @Override // defpackage.wf5
    public ah5 b(Class cls) {
        for (int i = 0; i < 2; i++) {
            wf5 wf5Var = ((wf5[]) this.b)[i];
            if (wf5Var.mo25c(cls)) {
                return wf5Var.b(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.wf5
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean mo25c(Class cls) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 9:
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((wf5[]) obj)[i2].mo25c(cls)) {
                    }
                    break;
                }
                break;
            default:
                for (int i3 = 0; i3 < 2; i3++) {
                    if (((sw5[]) obj)[i3].mo1c(cls)) {
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.rm3
    public void d() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 3:
                int i2 = WrapperColorOs6.i0;
                ((WrapperColorOs6) obj).m();
                break;
            case 4:
                int i3 = WrapperFire.k0;
                ((WrapperFire) obj).m();
                break;
            default:
                int i4 = WrapperParanoid.k0;
                ((WrapperParanoid) obj).n();
                break;
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        n5 n5Var = (n5) obj;
        Intent intent = n5Var.b;
        int i = n5Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            z65.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i);
        }
        int i2 = z65.e(intent, "ProxyBillingActivityV2").a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            z65.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
        }
        if (i2 != 0) {
            z65.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // defpackage.nf5
    public /* synthetic */ void j(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((ut5) this.b).A(str, i, th, bArr, map);
    }

    @Override // defpackage.er
    public void onConnected(Bundle bundle) {
        ((ob1) this.b).u();
    }

    @Override // defpackage.er
    public void onConnectionSuspended(int i) {
        ((ob1) this.b).onConnectionSuspended(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        /*
            r7 = this;
            java.lang.Class<org.chromium.support_lib_boundary.WebMessageBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessageBoundaryInterface.class
            java.lang.Object r9 = defpackage.ow.i(r0, r9)
            org.chromium.support_lib_boundary.WebMessageBoundaryInterface r9 = (org.chromium.support_lib_boundary.WebMessageBoundaryInterface) r9
            java.lang.reflect.InvocationHandler[] r0 = r9.getPorts()
            int r1 = r0.length
            io2[] r1 = new defpackage.io2[r1]
            r2 = 0
        L10:
            int r3 = r0.length
            if (r2 >= r3) goto L2b
            io2 r3 = new io2
            r4 = r0[r2]
            r5 = 21
            r3.<init>(r5)
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface> r5 = org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface.class
            java.lang.Object r4 = defpackage.ow.i(r5, r4)
            org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface r4 = (org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface) r4
            r3.b = r4
            r1[r2] = r3
            int r2 = r2 + 1
            goto L10
        L2b:
            mh r0 = defpackage.ed4.a
            boolean r0 = r0.b()
            if (r0 == 0) goto L60
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface.class
            java.lang.reflect.InvocationHandler r9 = r9.getMessagePayload()
            java.lang.Object r9 = defpackage.ow.i(r0, r9)
            org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface r9 = (org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface) r9
            int r0 = r9.getType()
            if (r0 == 0) goto L56
            r1 = 1
            if (r0 == r1) goto L4b
            r9 = 0
            r3 = r9
            goto L6a
        L4b:
            sc4 r0 = new sc4
            byte[] r9 = r9.getAsArrayBuffer()
            r0.<init>(r9)
        L54:
            r3 = r0
            goto L6a
        L56:
            sc4 r0 = new sc4
            java.lang.String r9 = r9.getAsString()
            r0.<init>(r9)
            goto L54
        L60:
            sc4 r0 = new sc4
            java.lang.String r9 = r9.getData()
            r0.<init>(r9)
            goto L54
        L6a:
            if (r3 == 0) goto L8c
            java.lang.Class<org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface> r9 = org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface.class
            java.lang.Object r9 = defpackage.ow.i(r9, r12)
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r9 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r9
            oa0 r12 = new oa0
            r0 = 2
            r12.<init>(r0, r9)
            java.lang.Object r9 = r9.getOrCreatePeer(r12)
            r6 = r9
            fo1 r6 = (defpackage.fo1) r6
            java.lang.Object r7 = r7.b
            r1 = r7
            ads_mobile_sdk.wa1 r1 = (ads_mobile_sdk.wa1) r1
            r2 = r8
            r4 = r10
            r5 = r11
            r1.onPostMessage(r2, r3, r4, r5, r6)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc4.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface
    public void onSuccess(InvocationHandler invocationHandler) {
        ArrayList arrayList;
        WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface = (WebViewStartUpResultBoundaryInterface) ow.i(WebViewStartUpResultBoundaryInterface.class, invocationHandler);
        Objects.requireNonNull(webViewStartUpResultBoundaryInterface);
        List<Throwable> blockingStartUpLocations = webViewStartUpResultBoundaryInterface.getBlockingStartUpLocations();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Throwable> it = blockingStartUpLocations.iterator();
        while (it.hasNext()) {
            arrayList2.add(new kd4(it.next()));
        }
        if (ed4.j.b()) {
            List<Throwable> asyncStartUpLocations = webViewStartUpResultBoundaryInterface.getAsyncStartUpLocations();
            arrayList = new ArrayList();
            Iterator<Throwable> it2 = asyncStartUpLocations.iterator();
            while (it2.hasNext()) {
                arrayList.add(new kd4(it2.next()));
            }
        } else {
            arrayList = null;
        }
        ((qs3) this.b).onSuccess((ld4) new jd4(arrayList2, arrayList, webViewStartUpResultBoundaryInterface));
    }

    public /* synthetic */ tc4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sw5
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public cx5 mo24b(Class cls) {
        for (int i = 0; i < 2; i++) {
            sw5 sw5Var = ((sw5[]) this.b)[i];
            if (sw5Var.mo1c(cls)) {
                return sw5Var.mo24b(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.xq5
    /* JADX INFO: renamed from: b */
    public boolean mo0b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((xq5[]) this.b)[i].mo0b(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xq5
    public or5 c(Class cls) {
        for (int i = 0; i < 2; i++) {
            xq5 xq5Var = ((xq5[]) this.b)[i];
            if (xq5Var.mo0b(cls)) {
                return xq5Var.c(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.si2
    public void onSuccess(Object obj) {
        ((hx3) ((la5) this.b).a).a.p();
    }
}
