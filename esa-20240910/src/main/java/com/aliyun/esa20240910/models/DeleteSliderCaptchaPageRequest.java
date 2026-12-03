// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteSliderCaptchaPageRequest extends TeaModel {
    /**
     * <p>The ID of the custom slider CAPTCHA page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50000001</p>
     */
    @NameInMap("Id")
    public Long id;

    public static DeleteSliderCaptchaPageRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSliderCaptchaPageRequest self = new DeleteSliderCaptchaPageRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSliderCaptchaPageRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
