// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class FindCodeRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("code")
    public String code;

    public static FindCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        FindCodeRequest self = new FindCodeRequest();
        return TeaModel.build(map, self);
    }

    public FindCodeRequest setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

}
