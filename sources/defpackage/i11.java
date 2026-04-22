package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i11 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public i11(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i = as3.a;
        n95.l("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static i11 a(Context context) {
        l92 l92Var = new l92(context, 29);
        String strO = l92Var.o("google_app_id");
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        return new i11(strO, l92Var.o("google_api_key"), l92Var.o("firebase_database_url"), l92Var.o("ga_trackingId"), l92Var.o("gcm_defaultSenderId"), l92Var.o("google_storage_bucket"), l92Var.o("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i11)) {
            return false;
        }
        i11 i11Var = (i11) obj;
        return mk5.A(this.b, i11Var.b) && mk5.A(this.a, i11Var.a) && mk5.A(this.c, i11Var.c) && mk5.A(this.d, i11Var.d) && mk5.A(this.e, i11Var.e) && mk5.A(this.f, i11Var.f) && mk5.A(this.g, i11Var.g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        l92 l92Var = new l92(this);
        l92Var.g(this.b, "applicationId");
        l92Var.g(this.a, "apiKey");
        l92Var.g(this.c, "databaseUrl");
        l92Var.g(this.e, "gcmSenderId");
        l92Var.g(this.f, "storageBucket");
        l92Var.g(this.g, "projectId");
        return l92Var.toString();
    }
}
