package defpackage;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.f5;
import ads_mobile_sdk.fy2;
import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm4 implements dm {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rm4(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dm
    public final my1 apply(Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                return ((fy2) obj3).a((b92) obj2, (List) obj);
            case 1:
                return ((fy2) obj3).a((b92) obj2, (Void) obj);
            default:
                return ((f5) obj3).a((Context) obj2, (Void) obj);
        }
    }
}
