// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class UnsubscribeDwsEventResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("cancelledCount")
    public Integer cancelledCount;

    /**
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("failedCount")
    public Integer failedCount;

    @NameInMap("items")
    public java.util.List<UnsubscribeDwsEventResponseBodyItems> items;

    /**
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("remainingActiveCount")
    public Integer remainingActiveCount;

    /**
     * <strong>example:</strong>
     * <p>0FAAEC9C-C6C8-5C87-AF8E-1195889BBXXX</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>CANCELLED</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <strong>example:</strong>
     * <p>asub_7c8b6e4f574c40acb1be73580cb29041</p>
     */
    @NameInMap("subscriptionId")
    public String subscriptionId;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static UnsubscribeDwsEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UnsubscribeDwsEventResponseBody self = new UnsubscribeDwsEventResponseBody();
        return TeaModel.build(map, self);
    }

    public UnsubscribeDwsEventResponseBody setCancelledCount(Integer cancelledCount) {
        this.cancelledCount = cancelledCount;
        return this;
    }
    public Integer getCancelledCount() {
        return this.cancelledCount;
    }

    public UnsubscribeDwsEventResponseBody setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }
    public Integer getFailedCount() {
        return this.failedCount;
    }

    public UnsubscribeDwsEventResponseBody setItems(java.util.List<UnsubscribeDwsEventResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<UnsubscribeDwsEventResponseBodyItems> getItems() {
        return this.items;
    }

    public UnsubscribeDwsEventResponseBody setRemainingActiveCount(Integer remainingActiveCount) {
        this.remainingActiveCount = remainingActiveCount;
        return this;
    }
    public Integer getRemainingActiveCount() {
        return this.remainingActiveCount;
    }

    public UnsubscribeDwsEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UnsubscribeDwsEventResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public UnsubscribeDwsEventResponseBody setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public UnsubscribeDwsEventResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class UnsubscribeDwsEventResponseBodyItemsCondition extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>[&quot;primary&quot;]</p>
         */
        @NameInMap("calendarIds")
        public java.util.List<String> calendarIds;

        /**
         * <strong>example:</strong>
         * <p>[&quot;eventCreated&quot;,&quot;eventUpdated&quot;]</p>
         */
        @NameInMap("changeTypes")
        public java.util.List<String> changeTypes;

        /**
         * <strong>example:</strong>
         * <p>cid+H54/dXSvbqLg3j1J560qw==</p>
         */
        @NameInMap("openConversationId")
        public String openConversationId;

        /**
         * <strong>example:</strong>
         * <p>dentryUuid_xxx</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <strong>example:</strong>
         * <p>team_file</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        /**
         * <strong>example:</strong>
         * <p>[&quot;creator&quot;,&quot;executor&quot;]</p>
         */
        @NameInMap("roleTypes")
        public java.util.List<String> roleTypes;

        /**
         * <strong>example:</strong>
         * <p>363784</p>
         */
        @NameInMap("targetUserId")
        public String targetUserId;

        public static UnsubscribeDwsEventResponseBodyItemsCondition build(java.util.Map<String, ?> map) throws Exception {
            UnsubscribeDwsEventResponseBodyItemsCondition self = new UnsubscribeDwsEventResponseBodyItemsCondition();
            return TeaModel.build(map, self);
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setCalendarIds(java.util.List<String> calendarIds) {
            this.calendarIds = calendarIds;
            return this;
        }
        public java.util.List<String> getCalendarIds() {
            return this.calendarIds;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setChangeTypes(java.util.List<String> changeTypes) {
            this.changeTypes = changeTypes;
            return this;
        }
        public java.util.List<String> getChangeTypes() {
            return this.changeTypes;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setOpenConversationId(String openConversationId) {
            this.openConversationId = openConversationId;
            return this;
        }
        public String getOpenConversationId() {
            return this.openConversationId;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setRoleTypes(java.util.List<String> roleTypes) {
            this.roleTypes = roleTypes;
            return this;
        }
        public java.util.List<String> getRoleTypes() {
            return this.roleTypes;
        }

        public UnsubscribeDwsEventResponseBodyItemsCondition setTargetUserId(String targetUserId) {
            this.targetUserId = targetUserId;
            return this;
        }
        public String getTargetUserId() {
            return this.targetUserId;
        }

    }

    public static class UnsubscribeDwsEventResponseBodyItems extends TeaModel {
        @NameInMap("condition")
        public UnsubscribeDwsEventResponseBodyItemsCondition condition;

        /**
         * <strong>example:</strong>
         * <p>UNSUBSCRIBE_FAILED</p>
         */
        @NameInMap("errorCode")
        public String errorCode;

        @NameInMap("errorMsg")
        public String errorMsg;

        /**
         * <strong>example:</strong>
         * <p>{&quot;openConversationId&quot;:&quot;cid+H54/dXSvbqLg3j1J560qw==&quot;}</p>
         */
        @NameInMap("filterRule")
        public String filterRule;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("success")
        public Boolean success;

        public static UnsubscribeDwsEventResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            UnsubscribeDwsEventResponseBodyItems self = new UnsubscribeDwsEventResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public UnsubscribeDwsEventResponseBodyItems setCondition(UnsubscribeDwsEventResponseBodyItemsCondition condition) {
            this.condition = condition;
            return this;
        }
        public UnsubscribeDwsEventResponseBodyItemsCondition getCondition() {
            return this.condition;
        }

        public UnsubscribeDwsEventResponseBodyItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public UnsubscribeDwsEventResponseBodyItems setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public UnsubscribeDwsEventResponseBodyItems setFilterRule(String filterRule) {
            this.filterRule = filterRule;
            return this;
        }
        public String getFilterRule() {
            return this.filterRule;
        }

        public UnsubscribeDwsEventResponseBodyItems setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

}
