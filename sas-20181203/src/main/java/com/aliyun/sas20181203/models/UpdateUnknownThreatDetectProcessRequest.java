// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateUnknownThreatDetectProcessRequest extends TeaModel {
    /**
     * <p>The process ID.</p>
     * <blockquote>
     * <p>Note: This parameter is required. If it is not provided, the API returns InvalidId (HTTP 400).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2026011210040602108912721603151374234</p>
     */
    @NameInMap("ProcessId")
    public String processId;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>remark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdateUnknownThreatDetectProcessRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateUnknownThreatDetectProcessRequest self = new UpdateUnknownThreatDetectProcessRequest();
        return TeaModel.build(map, self);
    }

    public UpdateUnknownThreatDetectProcessRequest setProcessId(String processId) {
        this.processId = processId;
        return this;
    }
    public String getProcessId() {
        return this.processId;
    }

    public UpdateUnknownThreatDetectProcessRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public UpdateUnknownThreatDetectProcessRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
