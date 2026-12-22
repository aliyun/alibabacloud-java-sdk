// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class UnsubscribeDwsEventRequest extends TeaModel {
    @NameInMap("filterConditions")
    public java.util.List<UnsubscribeDwsEventRequestFilterConditions> filterConditions;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>asub_7c8b6e4f574c40acb1be73580cb29041</p>
     */
    @NameInMap("subscriptionId")
    public String subscriptionId;

    public static UnsubscribeDwsEventRequest build(java.util.Map<String, ?> map) throws Exception {
        UnsubscribeDwsEventRequest self = new UnsubscribeDwsEventRequest();
        return TeaModel.build(map, self);
    }

    public UnsubscribeDwsEventRequest setFilterConditions(java.util.List<UnsubscribeDwsEventRequestFilterConditions> filterConditions) {
        this.filterConditions = filterConditions;
        return this;
    }
    public java.util.List<UnsubscribeDwsEventRequestFilterConditions> getFilterConditions() {
        return this.filterConditions;
    }

    public UnsubscribeDwsEventRequest setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public static class UnsubscribeDwsEventRequestFilterConditions extends TeaModel {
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

        public static UnsubscribeDwsEventRequestFilterConditions build(java.util.Map<String, ?> map) throws Exception {
            UnsubscribeDwsEventRequestFilterConditions self = new UnsubscribeDwsEventRequestFilterConditions();
            return TeaModel.build(map, self);
        }

        public UnsubscribeDwsEventRequestFilterConditions setCalendarIds(java.util.List<String> calendarIds) {
            this.calendarIds = calendarIds;
            return this;
        }
        public java.util.List<String> getCalendarIds() {
            return this.calendarIds;
        }

        public UnsubscribeDwsEventRequestFilterConditions setChangeTypes(java.util.List<String> changeTypes) {
            this.changeTypes = changeTypes;
            return this;
        }
        public java.util.List<String> getChangeTypes() {
            return this.changeTypes;
        }

        public UnsubscribeDwsEventRequestFilterConditions setOpenConversationId(String openConversationId) {
            this.openConversationId = openConversationId;
            return this;
        }
        public String getOpenConversationId() {
            return this.openConversationId;
        }

        public UnsubscribeDwsEventRequestFilterConditions setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public UnsubscribeDwsEventRequestFilterConditions setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public UnsubscribeDwsEventRequestFilterConditions setRoleTypes(java.util.List<String> roleTypes) {
            this.roleTypes = roleTypes;
            return this;
        }
        public java.util.List<String> getRoleTypes() {
            return this.roleTypes;
        }

        public UnsubscribeDwsEventRequestFilterConditions setTargetUserId(String targetUserId) {
            this.targetUserId = targetUserId;
            return this;
        }
        public String getTargetUserId() {
            return this.targetUserId;
        }

    }

}
