// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class ClaimCodeRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("aliuid")
    public Long aliuid;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("definitionCode")
    public String definitionCode;

    public static ClaimCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        ClaimCodeRequest self = new ClaimCodeRequest();
        return TeaModel.build(map, self);
    }

    public ClaimCodeRequest setAliuid(Long aliuid) {
        this.aliuid = aliuid;
        return this;
    }
    public Long getAliuid() {
        return this.aliuid;
    }

    public ClaimCodeRequest setDefinitionCode(String definitionCode) {
        this.definitionCode = definitionCode;
        return this;
    }
    public String getDefinitionCode() {
        return this.definitionCode;
    }

}
