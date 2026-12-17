// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeBinarySecurityPolicyRequest extends TeaModel {
    /**
     * <p>The policy name.</p>
     * <blockquote>
     * <p>Note: This parameter is actually required. If it is not provided, the API returns an InvalidParam (HTTP 400) error with the error message &quot;The parameter Name should not be empty&quot;.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>policy-auto-5patxz</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter because the system automatically retrieves the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeBinarySecurityPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeBinarySecurityPolicyRequest self = new DescribeBinarySecurityPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeBinarySecurityPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeBinarySecurityPolicyRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeBinarySecurityPolicyRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
