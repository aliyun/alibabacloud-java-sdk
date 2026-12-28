// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class HandleUnknownThreatDetectEventRequest extends TeaModel {
    /**
     * <p>The list of event IDs.</p>
     */
    @NameInMap("EventIdList")
    public java.util.List<String> eventIdList;

    /**
     * <p>The handling remark.</p>
     * 
     * <strong>example:</strong>
     * <p>Confirmed</p>
     */
    @NameInMap("HandleRemark")
    public String handleRemark;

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

    /**
     * <p>The event handling status. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Unhandled.</li>
     * <li><strong>2</strong>: Blocked.</li>
     * <li><strong>3</strong>: Ignored.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static HandleUnknownThreatDetectEventRequest build(java.util.Map<String, ?> map) throws Exception {
        HandleUnknownThreatDetectEventRequest self = new HandleUnknownThreatDetectEventRequest();
        return TeaModel.build(map, self);
    }

    public HandleUnknownThreatDetectEventRequest setEventIdList(java.util.List<String> eventIdList) {
        this.eventIdList = eventIdList;
        return this;
    }
    public java.util.List<String> getEventIdList() {
        return this.eventIdList;
    }

    public HandleUnknownThreatDetectEventRequest setHandleRemark(String handleRemark) {
        this.handleRemark = handleRemark;
        return this;
    }
    public String getHandleRemark() {
        return this.handleRemark;
    }

    public HandleUnknownThreatDetectEventRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public HandleUnknownThreatDetectEventRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
