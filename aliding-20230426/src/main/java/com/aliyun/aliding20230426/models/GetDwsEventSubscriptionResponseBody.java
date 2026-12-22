// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class GetDwsEventSubscriptionResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("activeItemCount")
    public Integer activeItemCount;

    /**
     * <strong>example:</strong>
     * <p>user_im_message_receive_group</p>
     */
    @NameInMap("eventKey")
    public String eventKey;

    /**
     * <strong>example:</strong>
     * <p>1797925556000</p>
     */
    @NameInMap("gmtCreate")
    public Long gmtCreate;

    /**
     * <strong>example:</strong>
     * <p>1797926002000</p>
     */
    @NameInMap("gmtModified")
    public Long gmtModified;

    @NameInMap("items")
    public java.util.List<GetDwsEventSubscriptionResponseBodyItems> items;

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
    @NameInMap("totalItemCount")
    public Integer totalItemCount;

    /**
     * <strong>example:</strong>
     * <p>375509</p>
     */
    @NameInMap("userId")
    public String userId;

    public static GetDwsEventSubscriptionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDwsEventSubscriptionResponseBody self = new GetDwsEventSubscriptionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDwsEventSubscriptionResponseBody setActiveItemCount(Integer activeItemCount) {
        this.activeItemCount = activeItemCount;
        return this;
    }
    public Integer getActiveItemCount() {
        return this.activeItemCount;
    }

    public GetDwsEventSubscriptionResponseBody setEventKey(String eventKey) {
        this.eventKey = eventKey;
        return this;
    }
    public String getEventKey() {
        return this.eventKey;
    }

    public GetDwsEventSubscriptionResponseBody setGmtCreate(Long gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    public GetDwsEventSubscriptionResponseBody setGmtModified(Long gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public Long getGmtModified() {
        return this.gmtModified;
    }

    public GetDwsEventSubscriptionResponseBody setItems(java.util.List<GetDwsEventSubscriptionResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<GetDwsEventSubscriptionResponseBodyItems> getItems() {
        return this.items;
    }

    public GetDwsEventSubscriptionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDwsEventSubscriptionResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public GetDwsEventSubscriptionResponseBody setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public GetDwsEventSubscriptionResponseBody setTotalItemCount(Integer totalItemCount) {
        this.totalItemCount = totalItemCount;
        return this;
    }
    public Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    public GetDwsEventSubscriptionResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public static class GetDwsEventSubscriptionResponseBodyItems extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>APP_UNSUBSCRIBE</p>
         */
        @NameInMap("cancelReason")
        public String cancelReason;

        /**
         * <strong>example:</strong>
         * <p>{&quot;openConversationId&quot;:&quot;cid+H54/dXSvbqLg3j1J560qw==&quot;}</p>
         */
        @NameInMap("filterRule")
        public String filterRule;

        /**
         * <strong>example:</strong>
         * <p>1797925556000</p>
         */
        @NameInMap("gmtCreate")
        public Long gmtCreate;

        /**
         * <strong>example:</strong>
         * <p>1797925936000</p>
         */
        @NameInMap("gmtModified")
        public Long gmtModified;

        /**
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("state")
        public String state;

        public static GetDwsEventSubscriptionResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            GetDwsEventSubscriptionResponseBodyItems self = new GetDwsEventSubscriptionResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public GetDwsEventSubscriptionResponseBodyItems setCancelReason(String cancelReason) {
            this.cancelReason = cancelReason;
            return this;
        }
        public String getCancelReason() {
            return this.cancelReason;
        }

        public GetDwsEventSubscriptionResponseBodyItems setFilterRule(String filterRule) {
            this.filterRule = filterRule;
            return this;
        }
        public String getFilterRule() {
            return this.filterRule;
        }

        public GetDwsEventSubscriptionResponseBodyItems setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDwsEventSubscriptionResponseBodyItems setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public GetDwsEventSubscriptionResponseBodyItems setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
