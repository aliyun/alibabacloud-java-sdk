// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class OpenServiceRequest extends TeaModel {
    /**
     * <p>Specifies whether to activate the service. This is a required JSON boolean value with no default value. Set to <code>false</code> to validate the API, authentication, identity, and request parameters only. A successful validation returns <code>TEST_OK</code> without actual activation. Set to <code>true</code> to initiate service activation. If <code>OPENING</code> is returned, the activation is still in progress. Repeatedly sending <code>true</code> still triggers an activation operation and is not a read-only status query. String values such as <code>true</code> or <code>false</code> are invalid.</p>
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
