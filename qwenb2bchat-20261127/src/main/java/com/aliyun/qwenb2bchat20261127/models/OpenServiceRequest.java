// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class OpenServiceRequest extends TeaModel {
    /**
     * <p>Required. The JSON boolean value with no default value. If set to false, the API only validates the interface, authentication, identity, and request parameters, and returns TEST_OK upon success without actual activation. If set to true, the API initiates service activation. If OPENING is returned, the activation is still being processed. Repeatedly sending true still triggers the activation operation and is not a read-only status query. String values such as true or false are invalid.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("openBenefits")
    public Boolean openBenefits;

    public static OpenServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        OpenServiceRequest self = new OpenServiceRequest();
        return TeaModel.build(map, self);
    }

    public OpenServiceRequest setOpenBenefits(Boolean openBenefits) {
        this.openBenefits = openBenefits;
        return this;
    }
    public Boolean getOpenBenefits() {
        return this.openBenefits;
    }

}
