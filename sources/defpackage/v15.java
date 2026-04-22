package defpackage;

import android.app.Application;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v15 implements zx5, o5, fu5, fe0 {
    public final Object a;

    public v15(AppMeasurementSdk appMeasurementSdk, kb kbVar) {
        this.a = kbVar;
        appMeasurementSdk.registerOnMeasurementEventListener(new d95(1, this));
    }

    @Override // defpackage.fu5
    public void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ut5 ut5Var = (ut5) this.a;
        if (!zIsEmpty) {
            ut5Var.b().y(new g00(this, str, str2, bundle, 10));
            return;
        }
        ji5 ji5Var = ut5Var.l;
        if (ji5Var != null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(str2, "AppId not known when logging event");
        }
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        pn5 pn5Var = (pn5) this.a;
        if (!gx3Var.i() && !((ey5) gx3Var).d) {
            Exception excF = gx3Var.f();
            if (excF instanceof kh) {
                int i = ((kh) excF).a.f;
                if (i == 43001 || i == 43002 || i == 43003 || i == 17) {
                    return ((pn5) pn5Var.c).a();
                }
                if (i == 43000) {
                    return wx4.z(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (i == 15) {
                    return wx4.z(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return gx3Var;
    }

    public Object c() {
        el5 el5Var = (el5) this.a;
        ContentResolver contentResolver = el5Var.a;
        Uri uri = el5Var.b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, el5.j, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        Map map = Collections.EMPTY_MAP;
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map xlVar = count <= 256 ? new xl(count) : new HashMap(count, 1.0f);
                    while (cursorQuery.moveToNext()) {
                        xlVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (cursorQuery.isAfterLast()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return xlVar;
                    }
                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    Map map3 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return map3;
                } finally {
                }
            } catch (RemoteException e) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);
                Map map4 = Collections.EMPTY_MAP;
                contentProviderClientAcquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th;
        }
    }

    public void d(int i, String str, List list, boolean z, boolean z2) {
        sb0 sb0Var;
        ph5 ph5Var = (ph5) this.a;
        int i2 = i - 1;
        if (i2 == 0) {
            if5 if5Var = ((ji5) ph5Var.b).f;
            ji5.l(if5Var);
            sb0Var = if5Var.n;
        } else if (i2 != 1) {
            if (i2 == 3) {
                if5 if5Var2 = ((ji5) ph5Var.b).f;
                ji5.l(if5Var2);
                sb0Var = if5Var2.o;
            } else if (i2 != 4) {
                if5 if5Var3 = ((ji5) ph5Var.b).f;
                ji5.l(if5Var3);
                sb0Var = if5Var3.m;
            } else if (z) {
                if5 if5Var4 = ((ji5) ph5Var.b).f;
                ji5.l(if5Var4);
                sb0Var = if5Var4.k;
            } else if (z2) {
                if5 if5Var5 = ((ji5) ph5Var.b).f;
                ji5.l(if5Var5);
                sb0Var = if5Var5.j;
            } else {
                if5 if5Var6 = ((ji5) ph5Var.b).f;
                ji5.l(if5Var6);
                sb0Var = if5Var6.l;
            }
        } else if (z) {
            if5 if5Var7 = ((ji5) ph5Var.b).f;
            ji5.l(if5Var7);
            sb0Var = if5Var7.h;
        } else if (z2) {
            if5 if5Var8 = ((ji5) ph5Var.b).f;
            ji5.l(if5Var8);
            sb0Var = if5Var8.g;
        } else {
            if5 if5Var9 = ((ji5) ph5Var.b).f;
            ji5.l(if5Var9);
            sb0Var = if5Var9.i;
        }
        int size = list.size();
        if (size == 1) {
            sb0Var.c(list.get(0), str);
            return;
        }
        if (size == 2) {
            sb0Var.d(list.get(0), list.get(1), str);
        } else if (size != 3) {
            sb0Var.b(str);
        } else {
            sb0Var.e(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        n5 n5Var = (n5) obj;
        Intent intent = n5Var.b;
        int i = n5Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            z65.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = z65.e(intent, "ProxyBillingActivityV2").a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.A;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            z65.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            z65.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public void f(int i, Object obj, pr5 pr5Var) throws a50 {
        fn5 fn5Var = (fn5) obj;
        fo5 fo5Var = (fo5) this.a;
        fo5Var.m((i << 3) | 2);
        fo5Var.m(fn5Var.b(pr5Var));
        pr5Var.h(fn5Var, fo5Var.a);
    }

    @Override // defpackage.ay5
    public Object g() {
        return new o65((Application) ((ay5) this.a).g());
    }

    public void h(int i, Object obj, pr5 pr5Var) throws a50 {
        fo5 fo5Var = (fo5) this.a;
        fo5Var.c(i, 3);
        pr5Var.h((fn5) obj, fo5Var.a);
        fo5Var.c(i, 4);
    }

    public /* synthetic */ v15(Object obj) {
        this.a = obj;
    }

    public v15() {
        this.a = new ey5();
    }

    public v15(fo5 fo5Var) {
        Charset charset = bq5.a;
        this.a = fo5Var;
        fo5Var.a = this;
    }
}
