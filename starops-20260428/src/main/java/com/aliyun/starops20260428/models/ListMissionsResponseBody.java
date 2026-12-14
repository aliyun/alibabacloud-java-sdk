// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListMissionsResponseBody extends TeaModel {
    /**
     * <p>The actual maximum number of records returned per page for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The list of mission summaries.</p>
     */
    @NameInMap("missions")
    public java.util.List<ListMissionsResponseBodyMissions> missions;

    /**
     * <p>The pagination cursor token for the next page. This field is empty if no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of missions that meet the filter criteria.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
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
         * <p>The mapping of human-in-the-loop (HIL) interactive card receiving targets, grouped by IM platform identifier. The identifiers are in lowercase and support dingtalk, feishu, lark, wecom, slack, and msteams.</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The ID of the region associated with the notification policy. It must be specified together with the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy. It must be specified together with the region.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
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
         * <p>The identifier of the Alibaba Cloud service that hosts the mission. This field is read-only and is empty for regular missions.</p>
         * 
         * <strong>example:</strong>
         * <p>apm</p>
         */
        @NameInMap("cloudProduct")
        public String cloudProduct;

        /**
         * <p>The time when the mission was created. The time is in the ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The name of the associated digital employee.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        @NameInMap("digitalEmployeeName")
        public String digitalEmployeeName;

        /**
         * <p>The display name of the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily inspection task</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether the mission is enabled overall.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The mission name. The name can contain lowercase letters, digits, hyphens (-), and underscores (_). It must start with a lowercase letter or a digit and can be up to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-ops-mission</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The notification policy configuration for the mission, including the event routing region, workspace, and human-in-the-loop (HIL) notification channels.</p>
         */
        @NameInMap("notificationPolicy")
        public ListMissionsResponseBodyMissionsNotificationPolicy notificationPolicy;

        /**
         * <p>The time when the mission was last updated. The time is in the ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>The custom variables at the mission level. The variables are key-value pairs in a JSON object, where the values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static ListMissionsResponseBodyMissions build(java.util.Map<String, ?> map) throws Exception {
            ListMissionsResponseBodyMissions self = new ListMissionsResponseBodyMissions();
            return TeaModel.build(map, self);
        }

        public ListMissionsResponseBodyMissions setCloudProduct(String cloudProduct) {
            this.cloudProduct = cloudProduct;
            return this;
        }
        public String getCloudProduct() {
            return this.cloudProduct;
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
