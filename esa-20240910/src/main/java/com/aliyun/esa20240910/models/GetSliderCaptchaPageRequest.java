// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetSliderCaptchaPageRequest extends TeaModel {
    /**
     * <p>The ID of the custom slider page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50000001</p>
     */
    @NameInMap("Id")
    public Long id;

    public static GetSliderCaptchaPageRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSliderCaptchaPageRequest self = new GetSliderCaptchaPageRequest();
        return TeaModel.build(map, self);
    }

    public GetSliderCaptchaPageRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
