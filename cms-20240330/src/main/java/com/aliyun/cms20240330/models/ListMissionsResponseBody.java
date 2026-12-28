// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListMissionsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of items returned per page in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The list of missions returned on the current page.</p>
     */
    @NameInMap("missions")
    public java.util.List<ListMissionsResponseBodyMissions> missions;

    /**
     * <p>The pagination cursor for the next page. If more results are available, pass this value as the nextToken parameter in the next request. If no more results are available, an empty string is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>pY4F9_xA2-Vw1Q6R3s0nBA</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the request. You can use the ID to locate and troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>7C3E1A5B-68E0-4D6C-92BB-8C7D6A1E5D20</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of missions that meet the filter conditions and are visible to the caller, including all pages.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListMissionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMissionsResponseBody self = new ListMissionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMissionsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMissionsResponseBody setMissions(java.util.List<ListMissionsResponseBodyMissions> missions) {
        this.missions = missions;
        return this;
    }
    public java.util.List<ListMissionsResponseBodyMissions> getMissions() {
        return this.missions;
    }

    public ListMissionsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMissionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListMissionsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListMissionsResponseBodyMissionsNotificationPolicy extends TeaModel {
        /**
         * <p>The HIL IM notification channels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C0123456789&quot;,&quot;displayName&quot;:&quot;Inspection notification group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The ID of the region used by the notification policy. An empty string is returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the workspace used by the notification policy. An empty string is returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-demo</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListMissionsResponseBodyMissionsNotificationPolicy build(java.util.Map<String, ?> map) throws Exception {
            ListMissionsResponseBodyMissionsNotificationPolicy self = new ListMissionsResponseBodyMissionsNotificationPolicy();
            return TeaModel.build(map, self);
        }

        public ListMissionsResponseBodyMissionsNotificationPolicy setHilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
            this.hilChannels = hilChannels;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        public ListMissionsResponseBodyMissionsNotificationPolicy setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListMissionsResponseBodyMissionsNotificationPolicy setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class ListMissionsResponseBodyMissions extends TeaModel {
        /**
         * <p>The time when the mission was created. The time is in the ISO 8601 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-01T00:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The name of the digital employee associated with the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>custom-emp</p>
         */
        @NameInMap("digitalEmployeeName")
        public String digitalEmployeeName;

        /**
         * <p>The display name of the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>Routine inspection task</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Indicates whether the mission is enabled. A value of true indicates that the mission is enabled. A value of false indicates that the mission is disabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The resource name of the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>plain-mission</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The notification policy of the mission, which includes the region, workspace, and human-in-the-loop (HIL) instant messaging notification channels.</p>
         */
        @NameInMap("notificationPolicy")
        public ListMissionsResponseBodyMissionsNotificationPolicy notificationPolicy;

        /**
         * <p>The time when the mission was last updated. The time is in the ISO 8601 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-02T00:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>The runtime variables of the mission, returned as an object consisting of variable names and string values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;ops-demo&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static ListMissionsResponseBodyMissions build(java.util.Map<String, ?> map) throws Exception {
            ListMissionsResponseBodyMissions self = new ListMissionsResponseBodyMissions();
            return TeaModel.build(map, self);
        }

        public ListMissionsResponseBodyMissions setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListMissionsResponseBodyMissions setDigitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
        }

        public ListMissionsResponseBodyMissions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListMissionsResponseBodyMissions setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListMissionsResponseBodyMissions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMissionsResponseBodyMissions setNotificationPolicy(ListMissionsResponseBodyMissionsNotificationPolicy notificationPolicy) {
            this.notificationPolicy = notificationPolicy;
            return this;
        }
        public ListMissionsResponseBodyMissionsNotificationPolicy getNotificationPolicy() {
            return this.notificationPolicy;
        }

        public ListMissionsResponseBodyMissions setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListMissionsResponseBodyMissions setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

}
