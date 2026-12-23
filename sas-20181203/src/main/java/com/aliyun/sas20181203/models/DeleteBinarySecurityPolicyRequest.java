// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteBinarySecurityPolicyRequest extends TeaModel {
    /**
     * <p>The name of the binary policy.</p>
     * <p>This parameter is required. If this parameter is not specified, the service returns InvalidParam (HTTP 400) with the error message The parameter Name should not be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-auto-bfu7pm</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the member accounts in the resource directory folder. This is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>42.120.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DeleteBinarySecurityPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteBinarySecurityPolicyRequest self = new DeleteBinarySecurityPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteBinarySecurityPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DeleteBinarySecurityPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteBinarySecurityPolicyRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DeleteBinarySecurityPolicyRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
