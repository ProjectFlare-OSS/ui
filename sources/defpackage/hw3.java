package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hw3 implements xf4, wx0 {
    public static final String j = g02.g("SystemFgDispatcher");
    public final ig4 a;
    public final x24 b;
    public final Object c = new Object();
    public String d;
    public final LinkedHashMap e;
    public final HashMap f;
    public final HashSet g;
    public final yf4 h;
    public SystemForegroundService i;

    public hw3(Context context) {
        ig4 ig4VarB = ig4.b(context);
        this.a = ig4VarB;
        x24 x24Var = ig4VarB.d;
        this.b = x24Var;
        this.d = null;
        this.e = new LinkedHashMap();
        this.g = new HashSet();
        this.f = new HashMap();
        this.h = new yf4(context, x24Var, this);
        ig4VarB.f.a(this);
    }

    public static Intent a(Context context, String str, h61 h61Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", h61Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", h61Var.b);
        intent.putExtra("KEY_NOTIFICATION", h61Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, h61 h61Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", h61Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", h61Var.b);
        intent.putExtra("KEY_NOTIFICATION", h61Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        Map.Entry entry;
        synchronized (this.c) {
            try {
                og4 og4Var = (og4) this.f.remove(str);
                if (og4Var != null ? this.g.remove(og4Var) : false) {
                    this.h.b(this.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h61 h61Var = (h61) this.e.remove(str);
        int i = 4;
        if (str.equals(this.d) && this.e.size() > 0) {
            Iterator it = this.e.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.d = (String) entry.getKey();
            if (this.i != null) {
                h61 h61Var2 = (h61) entry.getValue();
                SystemForegroundService systemForegroundService = this.i;
                systemForegroundService.b.post(new pi0(systemForegroundService, h61Var2.a, h61Var2.c, h61Var2.b));
                SystemForegroundService systemForegroundService2 = this.i;
                systemForegroundService2.b.post(new vr(h61Var2.a, i, systemForegroundService2));
            }
        }
        SystemForegroundService systemForegroundService3 = this.i;
        if (h61Var == null || systemForegroundService3 == null) {
            return;
        }
        g02 g02VarE = g02.e();
        String str2 = j;
        int i2 = h61Var.a;
        int i3 = h61Var.b;
        StringBuilder sb = new StringBuilder("Removing Notification (id: ");
        sb.append(i2);
        sb.append(", workSpecId: ");
        sb.append(str);
        sb.append(" ,notificationType: ");
        g02VarE.b(str2, pk4.n(sb, i3, ")"), new Throwable[0]);
        systemForegroundService3.b.post(new vr(h61Var.a, i, systemForegroundService3));
    }

    @Override // defpackage.xf4
    public final void d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            g02.e().b(j, s82.p("Constraints unmet for WorkSpec ", str), new Throwable[0]);
            ig4 ig4Var = this.a;
            ig4Var.d.o(new pr3(ig4Var, str, true));
        }
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        g02 g02VarE = g02.e();
        StringBuilder sb = new StringBuilder("Notifying with (id: ");
        sb.append(intExtra);
        sb.append(", workSpecId: ");
        sb.append(stringExtra);
        sb.append(", notificationType: ");
        g02VarE.b(j, pk4.n(sb, intExtra2, ")"), new Throwable[0]);
        if (notification == null || this.i == null) {
            return;
        }
        h61 h61Var = new h61(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.e;
        linkedHashMap.put(stringExtra, h61Var);
        if (TextUtils.isEmpty(this.d)) {
            this.d = stringExtra;
            SystemForegroundService systemForegroundService = this.i;
            systemForegroundService.b.post(new pi0(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.i;
        systemForegroundService2.b.post(new rj(systemForegroundService2, intExtra, notification, 4));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((h61) ((Map.Entry) it.next()).getValue()).b;
        }
        h61 h61Var2 = (h61) linkedHashMap.get(this.d);
        if (h61Var2 != null) {
            SystemForegroundService systemForegroundService3 = this.i;
            systemForegroundService3.b.post(new pi0(systemForegroundService3, h61Var2.a, h61Var2.c, i));
        }
    }

    @Override // defpackage.xf4
    public final void f(List list) {
    }

    public final void g() {
        this.i = null;
        synchronized (this.c) {
            this.h.c();
        }
        this.a.f.e(this);
    }
}
