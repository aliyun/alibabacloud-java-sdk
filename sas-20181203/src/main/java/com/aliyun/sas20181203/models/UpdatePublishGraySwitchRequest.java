// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdatePublishGraySwitchRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable the feature. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Enabled.</li>
     * <li><strong>0</strong>: Disabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("GraySwitchStatus")
    public Integer graySwitchStatus;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdatePublishGraySwitchRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePublishGraySwitchRequest self = new UpdatePublishGraySwitchRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePublishGraySwitchRequest setGraySwitchStatus(Integer graySwitchStatus) {
        this.graySwitchStatus = graySwitchStatus;
        return this;
    }
    public Integer getGraySwitchStatus() {
        return this.graySwitchStatus;
    }

    public UpdatePublishGraySwitchRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
