// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.captcha20230305.models;

import com.aliyun.tea.*;

public class VerifyIntelligentCaptchaRequest extends TeaModel {
    /**
     * <p>The verification parameter passed from the client.</p>
     * 
     * <strong>example:</strong>
     * <p>dsjidsjidsjkds*djsjdiskds</p>
     */
    @NameInMap("CaptchaVerifyParam")
    public String captchaVerifyParam;

    /**
     * <p>The scene ID.</p>
     * 
     * <strong>example:</strong>
     * <p>abcdefgh</p>
     */
    @NameInMap("SceneId")
    public String sceneId;

    public static VerifyIntelligentCaptchaRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyIntelligentCaptchaRequest self = new VerifyIntelligentCaptchaRequest();
        return TeaModel.build(map, self);
    }

    public VerifyIntelligentCaptchaRequest setCaptchaVerifyParam(String captchaVerifyParam) {
        this.captchaVerifyParam = captchaVerifyParam;
        return this;
    }
    public String getCaptchaVerifyParam() {
        return this.captchaVerifyParam;
    }

    public VerifyIntelligentCaptchaRequest setSceneId(String sceneId) {
        this.sceneId = sceneId;
        return this;
    }
    public String getSceneId() {
        return this.sceneId;
    }

}
