// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class OpenServiceRequest extends TeaModel {
    /**
     * <p>Specifies whether to actually activate the service. This is a required JSON Boolean value with no default value. <code>false</code> only verifies the interface, authentication, identity, and request parameters, and returns <code>TEST_OK</code> upon success without actual activation. <code>true</code> initiates service activation; if <code>OPENING</code> is returned, it is still being processed. Repeatedly sending <code>true</code> is still an activation operation, not a read-only status query. The strings <code>&quot;true&quot;</code> and <code>&quot;false&quot;</code> are invalid.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("openBenefits")
    public Boolean openBenefits;

    /**
     * <p>The tenant name displayed in the management console during the initial self-service activation.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample Technology</p>
     */
    @NameInMap("tenantName")
    public String tenantName;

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

    public OpenServiceRequest setTenantName(String tenantName) {
        this.tenantName = tenantName;
        return this;
    }
    public String getTenantName() {
        return this.tenantName;
    }

}
