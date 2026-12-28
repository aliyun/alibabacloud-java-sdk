// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OperateVirusEventsRequest extends TeaModel {
    /**
     * <p>Specifies whether to process all alerts. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Yes.</li>
     * <li><strong>0</strong>: No.</li>
     * </ul>
     * <p>If this parameter is set to 0 (No), you must also specify the operation scope by using the OperationRange parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("OperationAll")
    public Integer operationAll;

    /**
     * <p>The operation to perform on the alert event. Valid values:</p>
     * <ul>
     * <li><strong>default</strong>: Deep scan.</li>
     * <li><strong>ignore</strong>: Ignore.</li>
     * <li><strong>advance_mark_mis_info</strong>: Add to whitelist.</li>
     * <li><strong>manual_handled</strong>: Manually processed.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("OperationCode")
    public String operationCode;

    /**
     * <p>The scope of the operation.</p>
     * <p>This parameter is required when OperationAll is set to 0. If this parameter is not provided, the service returns an HTTP 400 fault with the error message &quot;illegal parameter operationRange&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;type&quot;:&quot;machine&quot;,&quot;list&quot;:[&quot;xxxxxxxxx-4cbf-4ca6-a1b7-8a09d1f86ab0&quot;]}]</p>
     */
    @NameInMap("OperationRange")
    public String operationRange;

    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static OperateVirusEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateVirusEventsRequest self = new OperateVirusEventsRequest();
        return TeaModel.build(map, self);
    }

    public OperateVirusEventsRequest setOperationAll(Integer operationAll) {
        this.operationAll = operationAll;
        return this;
    }
    public Integer getOperationAll() {
        return this.operationAll;
    }

    public OperateVirusEventsRequest setOperationCode(String operationCode) {
        this.operationCode = operationCode;
        return this;
    }
    public String getOperationCode() {
        return this.operationCode;
    }

    public OperateVirusEventsRequest setOperationRange(String operationRange) {
        this.operationRange = operationRange;
        return this;
    }
    public String getOperationRange() {
        return this.operationRange;
    }

    public OperateVirusEventsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
