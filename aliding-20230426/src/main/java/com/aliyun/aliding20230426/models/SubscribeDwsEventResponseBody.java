// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class SubscribeDwsEventResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>user_im_message_receive_group</p>
     */
    @NameInMap("eventKey")
    public String eventKey;

    /**
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("failedCount")
    public Integer failedCount;

    @NameInMap("items")
    public java.util.List<SubscribeDwsEventResponseBodyItems> items;

    /**
     * <strong>example:</strong>
     * <p>0FAAEC9C-C6C8-5C87-AF8E-1195889BBXXX</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>ACTIVE</p>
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
     * <p>2</p>
     */
    @NameInMap("successCount")
    public Integer successCount;

    /**
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    /**
     * <strong>example:</strong>
     * <p>375509</p>
     */
    @NameInMap("userId")
    public String userId;

    public static SubscribeDwsEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubscribeDwsEventResponseBody self = new SubscribeDwsEventResponseBody();
        return TeaModel.build(map, self);
    }

    public SubscribeDwsEventResponseBody setEventKey(String eventKey) {
        this.eventKey = eventKey;
        return this;
    }
    public String getEventKey() {
        return this.eventKey;
    }

    public SubscribeDwsEventResponseBody setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }
    public Integer getFailedCount() {
        return this.failedCount;
    }

    public SubscribeDwsEventResponseBody setItems(java.util.List<SubscribeDwsEventResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SubscribeDwsEventResponseBodyItems> getItems() {
        return this.items;
    }

    public SubscribeDwsEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubscribeDwsEventResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public SubscribeDwsEventResponseBody setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public SubscribeDwsEventResponseBody setSuccessCount(Integer successCount) {
        this.successCount = successCount;
        return this;
    }
    public Integer getSuccessCount() {
        return this.successCount;
    }

    public SubscribeDwsEventResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public SubscribeDwsEventResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public static class SubscribeDwsEventResponseBodyItemsCondition extends TeaModel {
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

        public static SubscribeDwsEventResponseBodyItemsCondition build(java.util.Map<String, ?> map) throws Exception {
            SubscribeDwsEventResponseBodyItemsCondition self = new SubscribeDwsEventResponseBodyItemsCondition();
            return TeaModel.build(map, self);
        }

        public SubscribeDwsEventResponseBodyItemsCondition setCalendarIds(java.util.List<String> calendarIds) {
            this.calendarIds = calendarIds;
            return this;
        }
        public java.util.List<String> getCalendarIds() {
            return this.calendarIds;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setChangeTypes(java.util.List<String> changeTypes) {
            this.changeTypes = changeTypes;
            return this;
        }
        public java.util.List<String> getChangeTypes() {
            return this.changeTypes;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setOpenConversationId(String openConversationId) {
            this.openConversationId = openConversationId;
            return this;
        }
        public String getOpenConversationId() {
            return this.openConversationId;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setRoleTypes(java.util.List<String> roleTypes) {
            this.roleTypes = roleTypes;
            return this;
        }
        public java.util.List<String> getRoleTypes() {
            return this.roleTypes;
        }

        public SubscribeDwsEventResponseBodyItemsCondition setTargetUserId(String targetUserId) {
            this.targetUserId = targetUserId;
            return this;
        }
        public String getTargetUserId() {
            return this.targetUserId;
        }

    }

    public static class SubscribeDwsEventResponseBodyItems extends TeaModel {
        @NameInMap("condition")
        public SubscribeDwsEventResponseBodyItemsCondition condition;

        /**
         * <strong>example:</strong>
         * <p>SUBSCRIBE_FAILED</p>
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

        public static SubscribeDwsEventResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SubscribeDwsEventResponseBodyItems self = new SubscribeDwsEventResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SubscribeDwsEventResponseBodyItems setCondition(SubscribeDwsEventResponseBodyItemsCondition condition) {
            this.condition = condition;
            return this;
        }
        public SubscribeDwsEventResponseBodyItemsCondition getCondition() {
            return this.condition;
        }

        public SubscribeDwsEventResponseBodyItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public SubscribeDwsEventResponseBodyItems setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public SubscribeDwsEventResponseBodyItems setFilterRule(String filterRule) {
            this.filterRule = filterRule;
            return this;
        }
        public String getFilterRule() {
            return this.filterRule;
        }

        public SubscribeDwsEventResponseBodyItems setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

}
