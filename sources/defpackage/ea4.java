package defpackage;

import ads_mobile_sdk.lj1;
import ads_mobile_sdk.ox;
import ads_mobile_sdk.vn0;
import ads_mobile_sdk.zl2;
import android.view.View;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperEMUI;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalAndroid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalEmoji;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalIOSAlt;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalRubber;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalWindowsPhone;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOxygenOs;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperRealme;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperVivo;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWindows10;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ea4 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ea4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ft3 ft3Var = (ft3) ((io2) obj).b;
                zv zvVar = new zv(ft3Var.e0, ft3Var.c0().o.a());
                zvVar.g0(ft3Var.t(), zvVar.x);
                break;
            case 1:
                xx1 xx1Var = (xx1) obj;
                xx1Var.b.b(xx1Var.a);
                break;
            case 2:
                WrapperAndroid wrapperAndroid = (WrapperAndroid) obj;
                int i2 = WrapperAndroid.m;
                rn2 panelActions = wrapperAndroid.getPanelActions();
                if (panelActions != null) {
                    o44 type = wrapperAndroid.getType();
                    type.getClass();
                    ((vm2) panelActions).w(type);
                }
                break;
            case 3:
                WrapperCustom wrapperCustom = (WrapperCustom) obj;
                int i3 = WrapperCustom.M;
                rn2 panelActions2 = wrapperCustom.getPanelActions();
                if (panelActions2 != null) {
                    o44 type2 = wrapperCustom.getType();
                    type2.getClass();
                    ((vm2) panelActions2).w(type2);
                }
                break;
            case 4:
                WrapperEMUI wrapperEMUI = (WrapperEMUI) obj;
                int i4 = WrapperEMUI.q;
                rn2 panelActions3 = wrapperEMUI.getPanelActions();
                if (panelActions3 != null) {
                    o44 type3 = wrapperEMUI.getType();
                    type3.getClass();
                    ((vm2) panelActions3).w(type3);
                }
                break;
            case 5:
                WrapperHorizontalAndroid wrapperHorizontalAndroid = (WrapperHorizontalAndroid) obj;
                int i5 = WrapperHorizontalAndroid.e;
                rn2 panelActions4 = wrapperHorizontalAndroid.getPanelActions();
                if (panelActions4 != null) {
                    o44 type4 = wrapperHorizontalAndroid.getType();
                    type4.getClass();
                    ((vm2) panelActions4).w(type4);
                }
                break;
            case 6:
                WrapperHorizontalEmoji wrapperHorizontalEmoji = (WrapperHorizontalEmoji) obj;
                int i6 = WrapperHorizontalEmoji.e;
                rn2 panelActions5 = wrapperHorizontalEmoji.getPanelActions();
                if (panelActions5 != null) {
                    o44 type5 = wrapperHorizontalEmoji.getType();
                    type5.getClass();
                    ((vm2) panelActions5).w(type5);
                }
                break;
            case 7:
                WrapperHorizontalIOSAlt wrapperHorizontalIOSAlt = (WrapperHorizontalIOSAlt) obj;
                int i7 = WrapperHorizontalIOSAlt.v;
                rn2 panelActions6 = wrapperHorizontalIOSAlt.getPanelActions();
                if (panelActions6 != null) {
                    o44 type6 = wrapperHorizontalIOSAlt.getType();
                    type6.getClass();
                    ((vm2) panelActions6).w(type6);
                }
                break;
            case 8:
                WrapperHorizontalOneUi wrapperHorizontalOneUi = (WrapperHorizontalOneUi) obj;
                int i8 = WrapperHorizontalOneUi.v;
                rn2 panelActions7 = wrapperHorizontalOneUi.getPanelActions();
                if (panelActions7 != null) {
                    o44 type7 = wrapperHorizontalOneUi.getType();
                    type7.getClass();
                    ((vm2) panelActions7).w(type7);
                }
                break;
            case 9:
                WrapperHorizontalRubber wrapperHorizontalRubber = (WrapperHorizontalRubber) obj;
                int i9 = WrapperHorizontalRubber.e;
                rn2 panelActions8 = wrapperHorizontalRubber.getPanelActions();
                if (panelActions8 != null) {
                    o44 type8 = wrapperHorizontalRubber.getType();
                    type8.getClass();
                    ((vm2) panelActions8).w(type8);
                }
                break;
            case 10:
                WrapperHorizontalWindowsPhone wrapperHorizontalWindowsPhone = (WrapperHorizontalWindowsPhone) obj;
                int i10 = WrapperHorizontalWindowsPhone.v;
                rn2 panelActions9 = wrapperHorizontalWindowsPhone.getPanelActions();
                if (panelActions9 != null) {
                    o44 type9 = wrapperHorizontalWindowsPhone.getType();
                    type9.getClass();
                    ((vm2) panelActions9).w(type9);
                }
                break;
            case 11:
                WrapperOneUi wrapperOneUi = (WrapperOneUi) obj;
                int i11 = WrapperOneUi.v;
                rn2 panelActions10 = wrapperOneUi.getPanelActions();
                if (panelActions10 != null) {
                    o44 type10 = wrapperOneUi.getType();
                    type10.getClass();
                    ((vm2) panelActions10).w(type10);
                }
                break;
            case 12:
                WrapperOneUi3 wrapperOneUi3 = (WrapperOneUi3) obj;
                int i12 = WrapperOneUi3.m0;
                rn2 panelActions11 = wrapperOneUi3.getPanelActions();
                if (panelActions11 != null) {
                    o44 type11 = wrapperOneUi3.getType();
                    type11.getClass();
                    ((vm2) panelActions11).w(type11);
                }
                break;
            case 13:
                WrapperOxygenOs wrapperOxygenOs = (WrapperOxygenOs) obj;
                int i13 = WrapperOxygenOs.e;
                rn2 panelActions12 = wrapperOxygenOs.getPanelActions();
                if (panelActions12 != null) {
                    o44 type12 = wrapperOxygenOs.getType();
                    type12.getClass();
                    ((vm2) panelActions12).w(type12);
                }
                break;
            case 14:
                WrapperRealme wrapperRealme = (WrapperRealme) obj;
                int i14 = WrapperRealme.e;
                rn2 panelActions13 = wrapperRealme.getPanelActions();
                if (panelActions13 != null) {
                    o44 type13 = wrapperRealme.getType();
                    type13.getClass();
                    ((vm2) panelActions13).w(type13);
                }
                break;
            case 15:
                WrapperVivo wrapperVivo = (WrapperVivo) obj;
                int i15 = WrapperVivo.f;
                rn2 panelActions14 = wrapperVivo.getPanelActions();
                if (panelActions14 != null) {
                    o44 type14 = wrapperVivo.getType();
                    type14.getClass();
                    ((vm2) panelActions14).w(type14);
                }
                break;
            case 16:
                WrapperWindows10 wrapperWindows10 = (WrapperWindows10) obj;
                int i16 = WrapperWindows10.i;
                rn2 panelActions15 = wrapperWindows10.getPanelActions();
                if (panelActions15 != null) {
                    o44 type15 = wrapperWindows10.getType();
                    type15.getClass();
                    ((vm2) panelActions15).w(type15);
                }
                break;
            case 17:
                lj1.a((lj1) obj, view);
                break;
            case 18:
                ox.a((zl2) obj, view);
                break;
            default:
                vn0.a((vn0) obj, view);
                break;
        }
    }
}
