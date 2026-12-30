// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class CheckCodeRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("aliuid")
    public Long aliuid;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("code")
    public String code;

    public static CheckCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckCodeRequest self = new CheckCodeRequest();
        return TeaModel.build(map, self);
    }

    public CheckCodeRequest setAliuid(Long aliuid) {
        this.aliuid = aliuid;
        return this;
    }
    public Long getAliuid() {
        return this.aliuid;
    }

    public CheckCodeRequest setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

}
