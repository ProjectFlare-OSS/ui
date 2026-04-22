package defpackage;

import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ur2 implements rr2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PermissionActivity b;

    public /* synthetic */ ur2(PermissionActivity permissionActivity, int i) {
        this.a = i;
        this.b = permissionActivity;
    }

    @Override // defpackage.rr2
    public final boolean j() {
        int i = this.a;
        PermissionActivity permissionActivity = this.b;
        switch (i) {
            case 0:
                return rj2.x(permissionActivity);
            default:
                return rj2.B(permissionActivity);
        }
    }
}
