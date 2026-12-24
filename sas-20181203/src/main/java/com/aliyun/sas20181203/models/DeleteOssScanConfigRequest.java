// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteOssScanConfigRequest extends TeaModel {
    /**
     * <p>The configuration ID. You can call the <a href="~~ListOssScanConfig~~">ListOssScanConfig</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>1589</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>To obtain this parameter, invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteOssScanConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteOssScanConfigRequest self = new DeleteOssScanConfigRequest();
        return TeaModel.build(map, self);
    }

    public DeleteOssScanConfigRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DeleteOssScanConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
