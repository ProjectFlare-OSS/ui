package defpackage;

import android.app.NotificationManager;
import android.media.AudioManager;
import android.os.CountDownTimer;
import android.util.Log;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jn3 extends CountDownTimer {
    public final /* synthetic */ long a;
    public final /* synthetic */ MIUISlideTrack b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn3(long j, MIUISlideTrack mIUISlideTrack) {
        super(j, 1000L);
        this.a = j;
        this.b = mIUISlideTrack;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        MIUISlideTrack mIUISlideTrack = this.b;
        mIUISlideTrack.setCountingDown(false);
        mIUISlideTrack.invalidate();
        in3 countDownTimerListener = mIUISlideTrack.getCountDownTimerListener();
        if (countDownTimerListener != null) {
            PanelMIUI panelMIUI = (PanelMIUI) ((s42) countDownTimerListener).b;
            int iOrdinal = panelMIUI.n0.ordinal();
            if (iOrdinal == 1) {
                if (panelMIUI.d0) {
                    try {
                        xg0 xg0Var = panelMIUI.s0;
                        if (xg0Var != null) {
                            ((NotificationManager) xg0Var.c).setInterruptionFilter(1);
                            return;
                        }
                        return;
                    } catch (SecurityException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (iOrdinal == 2 && panelMIUI.e0) {
                try {
                    l92 l92Var = panelMIUI.r0;
                    if (l92Var != null) {
                        ((AudioManager) l92Var.c).setRingerMode(2);
                    }
                } catch (SecurityException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        MIUISlideTrack mIUISlideTrack = this.b;
        mIUISlideTrack.setCountDownMillisLeft(j);
        mIUISlideTrack.setCountDownProgressPct(mIUISlideTrack.getCountDownMillisLeft() / this.a);
        Log.e("TAG", String.valueOf(mIUISlideTrack.getCountDownProgressPct()));
        mIUISlideTrack.setCountDownText(String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((mIUISlideTrack.getCountDownMillisLeft() / 3600000) % 60), Long.valueOf((mIUISlideTrack.getCountDownMillisLeft() / 60000) % 60), Long.valueOf((mIUISlideTrack.getCountDownMillisLeft() / 1000) % 60)}, 3)));
        mIUISlideTrack.getPaintCountdownText().getTextBounds(mIUISlideTrack.getCountDownText(), 0, mIUISlideTrack.getCountDownText().length(), mIUISlideTrack.getRectCountDownText());
        mIUISlideTrack.e();
        mIUISlideTrack.invalidate();
    }
}
