// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class GetRCSSignatureRequest extends TeaModel {
    /**
     * <p>The name of the 5G message signature.</p>
     * 
     * <strong>example:</strong>
     * <p>Chinese name example</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static GetRCSSignatureRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRCSSignatureRequest self = new GetRCSSignatureRequest();
        return TeaModel.build(map, self);
    }

    public GetRCSSignatureRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
