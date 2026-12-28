// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class IgnoreIdcProbeScanResultRequest extends TeaModel {
    /**
     * <p>Specifies the operation to perform. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Whitelist.</li>
     * <li><strong>2</strong>: Ignore.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IgnoreAction")
    public Integer ignoreAction;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The IDs of the scan results. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeIdcProbeScanResultList~~">DescribeIdcProbeScanResultList</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>332098932,332098964,332098963</p>
     */
    @NameInMap("ScanResultIds")
    public String scanResultIds;

    public static IgnoreIdcProbeScanResultRequest build(java.util.Map<String, ?> map) throws Exception {
        IgnoreIdcProbeScanResultRequest self = new IgnoreIdcProbeScanResultRequest();
        return TeaModel.build(map, self);
    }

    public IgnoreIdcProbeScanResultRequest setIgnoreAction(Integer ignoreAction) {
        this.ignoreAction = ignoreAction;
        return this;
    }
    public Integer getIgnoreAction() {
        return this.ignoreAction;
    }

    public IgnoreIdcProbeScanResultRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public IgnoreIdcProbeScanResultRequest setScanResultIds(String scanResultIds) {
        this.scanResultIds = scanResultIds;
        return this;
    }
    public String getScanResultIds() {
        return this.scanResultIds;
    }

}
