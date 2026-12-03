// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateSliderCaptchaPageResponseBody extends TeaModel {
    /**
     * <p>The ID of the slider CAPTCHA page.</p>
     * 
     * <strong>example:</strong>
     * <p>50000001</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>36af3fcc-43d0-441c-86b1-428951dc8225</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateSliderCaptchaPageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSliderCaptchaPageResponseBody self = new CreateSliderCaptchaPageResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSliderCaptchaPageResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public CreateSliderCaptchaPageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
