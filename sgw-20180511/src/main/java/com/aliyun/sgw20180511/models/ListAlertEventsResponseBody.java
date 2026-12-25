// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ListAlertEventsResponseBody extends TeaModel {
    /**
     * <p>The information about the alert events.</p>
     */
    @NameInMap("AlertEvents")
    public java.util.List<ListAlertEventsResponseBodyAlertEvents> alertEvents;

    /**
     * <p>The status code. A status code of 200 indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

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

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>395B1136-982E-4F95-BDCE-7323FFEF499E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * <ul>
     * <li>true: The call was successful.</li>
     * <li>false: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of alert events.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListAlertEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertEventsResponseBody self = new ListAlertEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertEventsResponseBody setAlertEvents(java.util.List<ListAlertEventsResponseBodyAlertEvents> alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }
    public java.util.List<ListAlertEventsResponseBodyAlertEvents> getAlertEvents() {
        return this.alertEvents;
    }

    public ListAlertEventsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAlertEventsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAlertEventsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertEventsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertEventsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListAlertEventsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertEventsResponseBodyAlertEvents extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>”“</p>
         */
        @NameInMap("AccountId")
        public Long accountId;

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>”“</p>
         */
        @NameInMap("Display")
        public Boolean display;

        /**
         * <p>The time when the alert was first triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>1761559501337</p>
         */
        @NameInMap("FirstTriggerTimestamp")
        public Long firstTriggerTimestamp;

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000dx594q3j5o663s8nx</p>
         */
        @NameInMap("GatewayId")
        public String gatewayId;

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>”“</p>
         */
        @NameInMap("GatewayStatus")
        public String gatewayStatus;

        /**
         * <p>The time when the alert was last triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>1761570323090</p>
         */
        @NameInMap("LastTriggerTimestamp")
        public Long lastTriggerTimestamp;

        /**
         * <p>The alert level. Valid value: warn.</p>
         * 
         * <strong>example:</strong>
         * <p>warn</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The region ID of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The share index ID.</p>
         * 
         * <strong>example:</strong>
         * <p>NFSnfs_share</p>
         */
        @NameInMap("ShareIndexId")
        public String shareIndexId;

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>”“</p>
         */
        @NameInMap("ShareStatus")
        public String shareStatus;

        /**
         * <p>The status of the alert event. Valid values:</p>
         * <ul>
         * <li>alerting: The alert is active.</li>
         * <li>restored: Restored to normal.</li>
         * <li>gatewayDeleted: The gateway is deleted.</li>
         * <li>shareDeleted: The share is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alerting</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The gateway cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sb-000iymnht76bdwsho0lm</p>
         */
        @NameInMap("StorageBundleId")
        public String storageBundleId;

        /**
         * <p>The alerting type. Valid values:</p>
         * <ul>
         * <li>throttling: Throttling.</li>
         * <li>uploadQueueFull: The upload queue is full.</li>
         * <li>lowMetaSpace: Insufficient metadata space.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>uploadQueueFull</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAlertEventsResponseBodyAlertEvents build(java.util.Map<String, ?> map) throws Exception {
            ListAlertEventsResponseBodyAlertEvents self = new ListAlertEventsResponseBodyAlertEvents();
            return TeaModel.build(map, self);
        }

        public ListAlertEventsResponseBodyAlertEvents setAccountId(Long accountId) {
            this.accountId = accountId;
            return this;
        }
        public Long getAccountId() {
            return this.accountId;
        }

        public ListAlertEventsResponseBodyAlertEvents setDisplay(Boolean display) {
            this.display = display;
            return this;
        }
        public Boolean getDisplay() {
            return this.display;
        }

        public ListAlertEventsResponseBodyAlertEvents setFirstTriggerTimestamp(Long firstTriggerTimestamp) {
            this.firstTriggerTimestamp = firstTriggerTimestamp;
            return this;
        }
        public Long getFirstTriggerTimestamp() {
            return this.firstTriggerTimestamp;
        }

        public ListAlertEventsResponseBodyAlertEvents setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public ListAlertEventsResponseBodyAlertEvents setGatewayStatus(String gatewayStatus) {
            this.gatewayStatus = gatewayStatus;
            return this;
        }
        public String getGatewayStatus() {
            return this.gatewayStatus;
        }

        public ListAlertEventsResponseBodyAlertEvents setLastTriggerTimestamp(Long lastTriggerTimestamp) {
            this.lastTriggerTimestamp = lastTriggerTimestamp;
            return this;
        }
        public Long getLastTriggerTimestamp() {
            return this.lastTriggerTimestamp;
        }

        public ListAlertEventsResponseBodyAlertEvents setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public ListAlertEventsResponseBodyAlertEvents setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListAlertEventsResponseBodyAlertEvents setShareIndexId(String shareIndexId) {
            this.shareIndexId = shareIndexId;
            return this;
        }
        public String getShareIndexId() {
            return this.shareIndexId;
        }

        public ListAlertEventsResponseBodyAlertEvents setShareStatus(String shareStatus) {
            this.shareStatus = shareStatus;
            return this;
        }
        public String getShareStatus() {
            return this.shareStatus;
        }

        public ListAlertEventsResponseBodyAlertEvents setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAlertEventsResponseBodyAlertEvents setStorageBundleId(String storageBundleId) {
            this.storageBundleId = storageBundleId;
            return this;
        }
        public String getStorageBundleId() {
            return this.storageBundleId;
        }

        public ListAlertEventsResponseBodyAlertEvents setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
