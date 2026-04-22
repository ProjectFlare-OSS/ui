package defpackage;

import ads_mobile_sdk.d00;
import ads_mobile_sdk.jo2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.http.UrlResponseInfo;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.FirebaseCommonRegistrar;
import com.tombayley.volumepanel.app.ui.views.LinearNoTouchChild;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h7 implements xu2, ig0, im, t80, du3, fe0, yo1, xm0, qv3, ob3, ki2, zv3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h7(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.im
    public void a(View view) throws IOException {
        cw cwVar = (cw) this.b;
        ji0 ji0Var = (ji0) this.c;
        view.getClass();
        PanelCustom panelCustom = (PanelCustom) view;
        cwVar.r0 = panelCustom;
        panelCustom.setIsSettingUpForPreview(true);
        PanelCustom panelCustom2 = cwVar.r0;
        panelCustom2.getClass();
        x43 x43Var = cwVar.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        ((ShimmerFrameLayout) x43Var.i).setVisibility(8);
        panelCustom2.W(ji0Var, false);
        panelCustom2.g();
        panelCustom2.b();
        o44 o44Var = o44.a;
        o44 o44Var2 = o44.b;
        o44 o44Var3 = o44.d;
        panelCustom2.setTypes(ei4.e(o44Var, o44Var2, o44Var3));
        panelCustom2.a(true);
        panelCustom2.setAnimateSliderProgressSets(false);
        panelCustom2.n(7, 10, o44Var);
        panelCustom2.n(4, 10, o44Var2);
        panelCustom2.n(6, 10, o44Var3);
        panelCustom2.setAnimateSliderProgressSets(true);
        x43 x43Var2 = cwVar.q0;
        if (x43Var2 == null) {
            um1.w("binding");
            throw null;
        }
        ((LinearNoTouchChild) x43Var2.f).addView(panelCustom2);
        panelCustom2.getLayoutParams().width = panelCustom2.i() ? -2 : -1;
        panelCustom2.requestLayout();
        PanelCustom panelCustom3 = cwVar.r0;
        panelCustom3.getClass();
        panelCustom3.setIsSettingUpForPreview(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:22:0x008b, B:24:0x0091, B:26:0x00a1, B:27:0x00ad), top: B:56:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    @Override // defpackage.ob3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7.apply(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d4 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #10 {all -> 0x0056, blocks: (B:11:0x003f, B:13:0x0042, B:14:0x0043, B:22:0x005f, B:62:0x00d0, B:64:0x00d4, B:66:0x00d7, B:70:0x00db, B:71:0x00dc, B:65:0x00d5), top: B:165:0x001b, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #10 {all -> 0x0056, blocks: (B:11:0x003f, B:13:0x0042, B:14:0x0043, B:22:0x005f, B:62:0x00d0, B:64:0x00d4, B:66:0x00d7, B:70:0x00db, B:71:0x00dc, B:65:0x00d5), top: B:165:0x001b, inners: #11 }] */
    /* JADX WARN: Type inference failed for: r0v15, types: [cb0] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [ey5] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v53, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // defpackage.fe0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(defpackage.gx3 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7.b(gx3):java.lang.Object");
    }

    @Override // defpackage.zv3
    public Object c() {
        int i = this.a;
        Object obj = this.c;
        l35 l35Var = (l35) this.b;
        switch (i) {
            case 20:
                Iterable iterable = (Iterable) obj;
                qb3 qb3Var = (qb3) l35Var.c;
                qb3Var.getClass();
                if (iterable.iterator().hasNext()) {
                    qb3Var.b().compileStatement("DELETE FROM events WHERE _id in ".concat(qb3.p(iterable))).execute();
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((qb3) l35Var.i).h(((Integer) r2.getValue()).intValue(), a02.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0225, code lost:
    
        defpackage.ki4.q("Missing required view with ID: ".concat(r1.getResources().getResourceName(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0234, code lost:
    
        throw r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0246, code lost:
    
        defpackage.ki4.q("Missing required view with ID: ".concat(r11.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0255, code lost:
    
        throw r20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r20v4, types: [java.lang.Throwable] */
    @Override // defpackage.xu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(androidx.preference.Preference r20) {
        /*
            Method dump skipped, instruction units count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7.d(androidx.preference.Preference):void");
    }

    @Override // defpackage.xm0
    public void e(az2 az2Var) {
        xm0 xm0Var = (xm0) this.b;
        xm0 xm0Var2 = (xm0) this.c;
        xm0Var.e(az2Var);
        xm0Var2.e(az2Var);
    }

    public Object f(os1 os1Var) {
        Class cls;
        bx2 bx2Var = (bx2) this.b;
        y7 y7Var = (y7) this.c;
        jw jwVarA = os1Var.a();
        switch (y7Var.a) {
            case 0:
                cls = t7.class;
                break;
            case 1:
                cls = f30.class;
                break;
            case 2:
                cls = uw2.class;
                break;
            case 3:
                cls = bz2.class;
                break;
            default:
                cls = cz2.class;
                break;
        }
        return bx2Var.a(jwVarA, cls);
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 19:
                Runnable runnable = (Runnable) obj;
                gx3Var.getClass();
                ((ws3) obj2).f().j(null);
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 22:
                d00.a((q70) obj2, (d00) obj, gx3Var);
                break;
            default:
                ((jo2) obj2).a((hx3) obj, gx3Var);
                break;
        }
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run, reason: collision with other method in class */
    public void mo20run() throws IOException {
        int i;
        xo1 xo1Var = (xo1) this.b;
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        ReadableByteChannel readableByteChannel = xo1Var.n;
        int i2 = 1;
        if (readableByteChannel != null) {
            xo1Var.w++;
            i = readableByteChannel.read(byteBuffer);
        } else {
            i = -1;
        }
        uo1 uo1Var = xo1Var.a;
        if (i != -1) {
            x64 x64Var = xo1Var.o;
            uo1Var.getClass();
            uo1Var.b(new j(uo1Var, x64Var, byteBuffer, 11), "onReadCompleted");
            return;
        }
        ReadableByteChannel readableByteChannel2 = xo1Var.n;
        if (readableByteChannel2 != null) {
            readableByteChannel2.close();
        }
        if (xo1Var.f.compareAndSet(5, 7)) {
            xo1Var.d(new po1(xo1Var, 2), "fireDisconnect");
            x64 x64Var2 = xo1Var.o;
            uo1Var.getClass();
            uo1Var.c(new to1(uo1Var, x64Var2, i2), "onSucceeded");
        }
    }

    @Override // defpackage.du3
    public gx3 then(Object obj) {
        ra0 ra0Var = (ra0) this.b;
        ta0 ta0Var = (ta0) this.c;
        synchronized (ra0Var) {
            ra0Var.c = wx4.A(ta0Var);
        }
        return wx4.A(ta0Var);
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        int i = this.a;
        Object obj = this.c;
        String str = (String) this.b;
        switch (i) {
            case 4:
                c80 c80Var = (c80) obj;
                try {
                    Trace.beginSection(str);
                    return c80Var.f.x(q7Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) q7Var.a(Context.class);
                int i2 = ((zz0) obj).a;
                String strValueOf = "";
                switch (i2) {
                    case 1:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 2:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 3:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new no(str, strValueOf);
        }
    }

    @Override // defpackage.ig0
    public Object run() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 1:
                return ((te) obj2).a.openConnection((URL) obj);
            default:
                tf tfVar = (tf) obj2;
                tfVar.a.onResponseStarted(tfVar.b, xf.b((UrlResponseInfo) obj));
                return null;
        }
    }
}
