// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class SubscribeDwsEventRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>biz-req-20261222-0001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>user_im_message_receive_group</p>
     */
    @NameInMap("eventKey")
    public String eventKey;

    @NameInMap("filterConditions")
    public java.util.List<SubscribeDwsEventRequestFilterConditions> filterConditions;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>375509</p>
     */
    @NameInMap("userId")
    public String userId;

    public static SubscribeDwsEventRequest build(java.util.Map<String, ?> map) throws Exception {
        SubscribeDwsEventRequest self = new SubscribeDwsEventRequest();
        return TeaModel.build(map, self);
    }

    public SubscribeDwsEventRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubscribeDwsEventRequest setEventKey(String eventKey) {
        this.eventKey = eventKey;
        return this;
    }
    public String getEventKey() {
        return this.eventKey;
    }

    public SubscribeDwsEventRequest setFilterConditions(java.util.List<SubscribeDwsEventRequestFilterConditions> filterConditions) {
        this.filterConditions = filterConditions;
        return this;
    }
    public java.util.List<SubscribeDwsEventRequestFilterConditions> getFilterConditions() {
        return this.filterConditions;
    }

    public SubscribeDwsEventRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public static class SubscribeDwsEventRequestFilterConditions extends TeaModel {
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

        public static SubscribeDwsEventRequestFilterConditions build(java.util.Map<String, ?> map) throws Exception {
            SubscribeDwsEventRequestFilterConditions self = new SubscribeDwsEventRequestFilterConditions();
            return TeaModel.build(map, self);
        }

        public SubscribeDwsEventRequestFilterConditions setCalendarIds(java.util.List<String> calendarIds) {
            this.calendarIds = calendarIds;
            return this;
        }
        public java.util.List<String> getCalendarIds() {
            return this.calendarIds;
        }

        public SubscribeDwsEventRequestFilterConditions setChangeTypes(java.util.List<String> changeTypes) {
            this.changeTypes = changeTypes;
            return this;
        }
        public java.util.List<String> getChangeTypes() {
            return this.changeTypes;
        }

        public SubscribeDwsEventRequestFilterConditions setOpenConversationId(String openConversationId) {
            this.openConversationId = openConversationId;
            return this;
        }
        public String getOpenConversationId() {
            return this.openConversationId;
        }

        public SubscribeDwsEventRequestFilterConditions setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public SubscribeDwsEventRequestFilterConditions setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public SubscribeDwsEventRequestFilterConditions setRoleTypes(java.util.List<String> roleTypes) {
            this.roleTypes = roleTypes;
            return this;
        }
        public java.util.List<String> getRoleTypes() {
            return this.roleTypes;
        }

        public SubscribeDwsEventRequestFilterConditions setTargetUserId(String targetUserId) {
            this.targetUserId = targetUserId;
            return this;
        }
        public String getTargetUserId() {
            return this.targetUserId;
        }

    }

}
