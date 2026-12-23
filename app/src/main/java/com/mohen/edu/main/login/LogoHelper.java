package com.mohen.edu.main.login;

import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class LogoHelper {
    public static void setLoginLogo(int i, ImageView imageView) {
        if (i == -1) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            if (i == 0) {
                imageView.setImageResource(R.drawable.logo_main_mohen);
                return;
            }
            if (i == 1) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng);
                return;
            }
            if (i == 2) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
                return;
            }
            if (i == 3) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng);
                return;
            }
            if (i == 4) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
                return;
            }
            if (i == 5) {
                imageView.setImageResource(R.drawable.logo_main_mohen);
                imageView.setVisibility(8);
                return;
            }
            if (i == 6) {
                imageView.setImageResource(R.drawable.logo_main_mohen);
                return;
            }
            if (i == 7) {
                imageView.setImageResource(R.drawable.logo_main_qizhi);
                return;
            }
            if (i == 8) {
                imageView.setImageResource(R.drawable.logo_main_rongjie);
                return;
            }
            if (i == 9) {
                imageView.setImageResource(R.drawable.logo_main_le_jiao_you_xue);
                return;
            }
            if (i == 10) {
                imageView.setImageResource(R.drawable.logo_main_weilai);
                return;
            }
            if (i == 11) {
                imageView.setImageResource(R.drawable.logo_main_qinghong);
                return;
            }
            if (i == 12) {
                imageView.setImageResource(R.drawable.logo_main_you_li_pu);
                return;
            } else if (i == 13) {
                imageView.setImageResource(R.drawable.logo_mobile);
                return;
            } else {
                if (i == 16) {
                    imageView.setImageResource(R.drawable.logo_main_baize);
                    return;
                }
                return;
            }
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            if (i == 0) {
                imageView.setImageResource(R.drawable.logo_main_mohen_eyes);
                return;
            }
            if (i == 1) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng_eyes);
                return;
            }
            if (i == 2) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
                return;
            }
            if (i == 3) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng_eyes);
                return;
            }
            if (i == 4) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
                return;
            }
            if (i == 5) {
                imageView.setImageResource(R.drawable.logo_main_mohen_eyes);
                imageView.setVisibility(8);
                return;
            }
            if (i == 6) {
                imageView.setImageResource(R.drawable.logo_main_mohen_eyes);
                return;
            }
            if (i == 7) {
                imageView.setImageResource(R.drawable.logo_main_qizhi_eyes);
                return;
            }
            if (i == 8) {
                imageView.setImageResource(R.drawable.logo_main_rongjie_eyes);
                return;
            }
            if (i == 9) {
                imageView.setImageResource(R.drawable.logo_main_le_jiao_you_xue_eyes);
                return;
            }
            if (i == 10) {
                imageView.setImageResource(R.drawable.logo_main_weilai_eyes);
                return;
            }
            if (i == 11) {
                imageView.setImageResource(R.drawable.logo_main_qinghong_eyes);
                return;
            }
            if (i == 12) {
                imageView.setImageResource(R.drawable.logo_main_you_li_pu_eyes);
            } else if (i == 13) {
                imageView.setImageResource(R.drawable.logo_mobile);
            } else if (i == 16) {
                imageView.setImageResource(R.drawable.logo_main_baize_eyes);
            }
        }
    }

    public static void setLauncherLogo(int i, ImageView imageView, TextView textView) {
        if (i == -1) {
            imageView.setVisibility(8);
            textView.setText(R.string.launcher_main_null_text);
        } else {
            imageView.setVisibility(0);
        }
        if (i == 0) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_mohen);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_mohen_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_mohen);
            return;
        }
        if (i == 1) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_zhiheng);
            return;
        }
        if (i == 2) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_gongsheng);
            return;
        }
        if (i == 3) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_zhiheng_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_zhiheng);
            return;
        }
        if (i == 4) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_gongsheng_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_gongsheng);
            return;
        }
        if (i == 5) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_mohen);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_mohen_eyes);
            }
            textView.setText(R.string.launcher_main_null_text);
            return;
        }
        if (i == 6) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_double_gongsheng_mohen);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_double_gongsheng_mohen_eyes);
            }
            textView.setText(R.string.launcher_main_null_text);
            return;
        }
        if (i == 7) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_qizhi);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_qizhi_eyes);
            }
            textView.setText(R.string.launche_main_title_text_qizhi);
            return;
        }
        if (i == 5) {
            if (ProtectedEyesUtils.getUIMode() == 0 || ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setVisibility(8);
            }
            textView.setText(R.string.launcher_main_null_text);
            return;
        }
        if (i == 8) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_rongjie);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_rongjie_eyes);
            }
            textView.setText(R.string.launcher_main_title_text_rongjie);
            return;
        }
        if (i == 9) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_le_jiao_you_xue);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_le_jiao_you_xue_eyes);
            }
            textView.setText(R.string.launcher_main_le_jiao_you_xue);
            return;
        }
        if (i == 10) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_weilai);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_weilai_eyes);
            }
            textView.setText(R.string.launcher_main_title_wei_lai);
            return;
        }
        if (i == 11) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_qinghong);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_qinghong_eyes);
            }
            textView.setText(R.string.launcher_main_title_qing_hong);
            return;
        }
        if (i == 12) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_you_li_pu);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_you_li_pu_eyes);
            }
            textView.setText(R.string.launcher_main_title_you_li_pu);
            return;
        }
        if (i == 13) {
            if (ProtectedEyesUtils.getUIMode() == 0 || ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_mobile);
            }
            textView.setText(R.string.launcher_main_title_mobile);
            return;
        }
        if (i == 16) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.logo_main_baize);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.logo_main_baize_eyes);
            }
            textView.setText(R.string.launcher_main_title_baize);
        }
    }

    public static void setNewLogo(int i, ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (i == -1) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        if (z) {
            if (i == 0) {
                imageView.setImageResource(R.mipmap.logo_belong_mohen_day);
                return;
            }
            if (i == 14) {
                imageView.setImageResource(R.mipmap.logo_from_weilai_day);
                return;
            } else if (i == 15) {
                imageView.setImageResource(R.mipmap.logo_from_sanxiao_day);
                return;
            } else {
                if (i == 16) {
                    imageView.setImageResource(R.mipmap.logo_belong_baize_day);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            imageView.setImageResource(R.mipmap.logo_belong_mohen_night);
            return;
        }
        if (i == 14) {
            imageView.setImageResource(R.mipmap.logo_from_weilai_night);
        } else if (i == 15) {
            imageView.setImageResource(R.mipmap.logo_from_sanxiao_night);
        } else if (i == 16) {
            imageView.setImageResource(R.mipmap.logo_belong_baize_night);
        }
    }
}
