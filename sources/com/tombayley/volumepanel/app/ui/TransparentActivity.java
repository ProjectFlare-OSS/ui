package com.tombayley.volumepanel.app.ui;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import defpackage.ab;
import defpackage.d42;
import defpackage.eo2;
import defpackage.f52;
import defpackage.f62;
import defpackage.g7;
import defpackage.j00;
import defpackage.k;
import defpackage.l24;
import defpackage.m0;
import defpackage.n0;
import defpackage.n24;
import defpackage.p5;
import defpackage.q7;
import defpackage.ra;
import defpackage.tk3;
import defpackage.u5;
import defpackage.um1;
import defpackage.vh;
import defpackage.wa;
import defpackage.xw;
import defpackage.z51;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class TransparentActivity extends vh {
    public static final /* synthetic */ int A = 0;

    @Override // defpackage.z61, defpackage.n80, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            um1.p(this, i2, intent);
            if (i2 == -1) {
                finish();
            }
        }
    }

    @Override // defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        z51.A(this);
        super.onCreate(bundle);
        final int i = 1;
        setFinishOnTouchOutside(true);
        int i2 = 9;
        u5 u5VarL = l(new tk3(9), new p5(i));
        int intExtra = getIntent().getIntExtra("extra_type", -1);
        final int i3 = 0;
        int i4 = 5;
        int i5 = 4;
        if (intExtra == 1) {
            d42 d42Var = new d42(this);
            d42Var.y(R.string.permission_required);
            d42Var.r(R.string.permission_required_dnd);
            ((wa) d42Var.c).m = true;
            d42Var.v(android.R.string.ok, new DialogInterface.OnClickListener(this) { // from class: m24
                public final /* synthetic */ TransparentActivity b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i6) {
                    int i7 = i3;
                    TransparentActivity transparentActivity = this.b;
                    switch (i7) {
                        case 0:
                            int i8 = TransparentActivity.A;
                            dialogInterface.dismiss();
                            rj2.F(transparentActivity, null);
                            break;
                        default:
                            int i9 = TransparentActivity.A;
                            try {
                                Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                data.getClass();
                                transparentActivity.startActivityForResult(data, -1);
                            } catch (ActivityNotFoundException e) {
                                Log.e("VolumeStyles", "", e);
                                FirebaseCrashlytics.getInstance().recordException(e);
                                q04.b(transparentActivity, R.string.permission_error_grant_manually, 1).show();
                            }
                            dialogInterface.dismiss();
                            break;
                    }
                }
            });
            d42Var.t(android.R.string.cancel, new k(15));
            ab abVarD = d42Var.d();
            abVarD.setOnDismissListener(new n0(i4, this));
            abVarD.setOnCancelListener(new m0(i5, this));
            abVarD.show();
            return;
        }
        int i6 = 2;
        if (intExtra == 2) {
            d42 d42Var2 = new d42(this);
            d42Var2.y(R.string.permission_required);
            d42Var2.r(R.string.permission_required_write_setings);
            ((wa) d42Var2.c).m = true;
            d42Var2.v(android.R.string.ok, new DialogInterface.OnClickListener(this) { // from class: m24
                public final /* synthetic */ TransparentActivity b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i62) {
                    int i7 = i;
                    TransparentActivity transparentActivity = this.b;
                    switch (i7) {
                        case 0:
                            int i8 = TransparentActivity.A;
                            dialogInterface.dismiss();
                            rj2.F(transparentActivity, null);
                            break;
                        default:
                            int i9 = TransparentActivity.A;
                            try {
                                Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                data.getClass();
                                transparentActivity.startActivityForResult(data, -1);
                            } catch (ActivityNotFoundException e) {
                                Log.e("VolumeStyles", "", e);
                                FirebaseCrashlytics.getInstance().recordException(e);
                                q04.b(transparentActivity, R.string.permission_error_grant_manually, 1).show();
                            }
                            dialogInterface.dismiss();
                            break;
                    }
                }
            });
            d42Var2.t(android.R.string.cancel, new k(16));
            ab abVarD2 = d42Var2.d();
            abVarD2.setOnDismissListener(new n0(i4, this));
            abVarD2.setOnCancelListener(new m0(i5, this));
            abVarD2.show();
            return;
        }
        if (intExtra == 3) {
            n24 n24Var = new n24(this, i3);
            f52 f52Var = new f52(this);
            f52Var.e(getString(R.string.control_cast_volume));
            f52Var.b(getString(R.string.control_cast_volume_desc));
            f52Var.d = true;
            f52Var.d(getString(R.string.enable), R.drawable.ic_check, new j00(0, n24Var));
            f52Var.c(getString(android.R.string.cancel), R.drawable.ic_close, new xw(8));
            r(f52Var.a());
            return;
        }
        if (intExtra != 4) {
            if (intExtra != 5) {
                finish();
                return;
            }
            f62 f62Var = new f62(28, u5VarL);
            f52 f52Var2 = new f52(this);
            f52Var2.e(getString(R.string.permission_required));
            f52Var2.b(getString(R.string.dialog_bt_connect_desc));
            f52Var2.d = true;
            f52Var2.d(getString(android.R.string.ok), R.drawable.ic_check, new g7(i6, f62Var));
            f52Var2.c(getString(android.R.string.cancel), R.drawable.ic_close, new xw(1));
            r(f52Var2.a());
            return;
        }
        eo2 eo2Var = eo2.O;
        if (eo2Var != null) {
            eo2Var.e(null);
        }
        n24 n24Var2 = new n24(this, i);
        ra raVar = new ra(i2);
        f52 f52Var3 = new f52(this);
        f52Var3.e(getString(R.string.permission_screen_capture_blur));
        f52Var3.b(getString(R.string.permission_screen_capture_blur_service_dialog_desc));
        f52Var3.d = true;
        f52Var3.d(getString(R.string.enable), R.drawable.ic_check, new g7(25, n24Var2));
        f52Var3.c(getString(R.string.disable_blur), R.drawable.ic_close, new g7(26, raVar));
        r(f52Var3.a());
    }

    public final void r(q7 q7Var) {
        q7Var.e = new l24(this);
        int i = 0;
        ((ab) q7Var.a).setOnDismissListener(new n0(i, q7Var));
        q7Var.f = new l24(this);
        ((ab) q7Var.a).setOnCancelListener(new m0(i, q7Var));
        q7Var.v();
    }
}
