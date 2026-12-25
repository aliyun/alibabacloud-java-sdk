// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ListAlertEventsRequest extends TeaModel {
    /**
     * <p>The end timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1761570323090</p>
     */
    @NameInMap("FirstTriggerTimestampEndTime")
    public Long firstTriggerTimestampEndTime;

    /**
     * <p>The start timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1761559501337</p>
     */
    @NameInMap("FirstTriggerTimestampStartTime")
    public Long firstTriggerTimestampStartTime;

    /**
     * <p>The gateway ID.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbvq***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The region ID of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("GatewayRegionId")
    public String gatewayRegionId;

    /**
     * <p>The page number of the gateway list.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in the gateway list.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The share name.</p>
     * 
     * <strong>example:</strong>
     * <p>nfs_share</p>
     */
    @NameInMap("ShareIndexId")
    public String shareIndexId;

    /**
     * <p>The status of the alert events to list. Valid values:</p>
     * <ul>
     * <li><strong>alerting</strong>: Lists only active alert events.</li>
     * <li>Empty: Lists all alert events.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>alerting</p>
     */
    @NameInMap("Status")
    public String status;

    public static ListAlertEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertEventsRequest self = new ListAlertEventsRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertEventsRequest setFirstTriggerTimestampEndTime(Long firstTriggerTimestampEndTime) {
        this.firstTriggerTimestampEndTime = firstTriggerTimestampEndTime;
        return this;
    }
    public Long getFirstTriggerTimestampEndTime() {
        return this.firstTriggerTimestampEndTime;
    }

    public ListAlertEventsRequest setFirstTriggerTimestampStartTime(Long firstTriggerTimestampStartTime) {
        this.firstTriggerTimestampStartTime = firstTriggerTimestampStartTime;
        return this;
    }
    public Long getFirstTriggerTimestampStartTime() {
        return this.firstTriggerTimestampStartTime;
    }

    public ListAlertEventsRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ListAlertEventsRequest setGatewayRegionId(String gatewayRegionId) {
        this.gatewayRegionId = gatewayRegionId;
        return this;
    }
    public String getGatewayRegionId() {
        return this.gatewayRegionId;
    }

    public ListAlertEventsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertEventsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertEventsRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ListAlertEventsRequest setShareIndexId(String shareIndexId) {
        this.shareIndexId = shareIndexId;
        return this;
    }
    public String getShareIndexId() {
        return this.shareIndexId;
    }

    public ListAlertEventsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
