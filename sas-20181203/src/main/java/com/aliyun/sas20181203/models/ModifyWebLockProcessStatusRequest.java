// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyWebLockProcessStatusRequest extends TeaModel {
    /**
     * <p>Specifies whether to simultaneously process servers that run the same process. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: No.</li>
     * <li><strong>1</strong>: Yes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DealAll")
    public Integer dealAll;

    /**
     * <p>The operation parameters passed when you set the status of tamper-proofing processes in batches. The parameters are passed in JSON format.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;processPath&quot;:&quot;/etc/test1&quot;,&quot;uuid&quot;:&quot;0c1714dc-f7a3-4265-8364-7aa3fce8****&quot;},{&quot;processPath&quot;:&quot;/etc/test2&quot;,&quot;uuid&quot;:&quot;1cc45e7d-7698-4b2c-89d8-e8cba407****&quot;}]</p>
     */
    @NameInMap("OperateInfo")
    public String operateInfo;

    /**
     * <p>The list of process paths.</p>
     */
    @NameInMap("ProcessPath")
    public java.util.List<String> processPath;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The status of the tamper-proofing process. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Remove from the whitelist.</li>
     * <li><strong>1</strong>: Add to the whitelist.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    /**
     * <p>The UUID of the server for which you want to set the tamper-proofing process status. This parameter is required. If this parameter is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is uuid&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>bc8510e7-7327-4030-b75c-956e434d****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static ModifyWebLockProcessStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyWebLockProcessStatusRequest self = new ModifyWebLockProcessStatusRequest();
        return TeaModel.build(map, self);
    }

    public ModifyWebLockProcessStatusRequest setDealAll(Integer dealAll) {
        this.dealAll = dealAll;
        return this;
    }
    public Integer getDealAll() {
        return this.dealAll;
    }

    public ModifyWebLockProcessStatusRequest setOperateInfo(String operateInfo) {
        this.operateInfo = operateInfo;
        return this;
    }
    public String getOperateInfo() {
        return this.operateInfo;
    }

    public ModifyWebLockProcessStatusRequest setProcessPath(java.util.List<String> processPath) {
        this.processPath = processPath;
        return this;
    }
    public java.util.List<String> getProcessPath() {
        return this.processPath;
    }

    public ModifyWebLockProcessStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyWebLockProcessStatusRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public ModifyWebLockProcessStatusRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
