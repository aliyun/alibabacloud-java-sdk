// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateSliderCaptchaPageResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>36af3fcc-43d0-441c-86b1-428951dc8225</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateSliderCaptchaPageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSliderCaptchaPageResponseBody self = new UpdateSliderCaptchaPageResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSliderCaptchaPageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
