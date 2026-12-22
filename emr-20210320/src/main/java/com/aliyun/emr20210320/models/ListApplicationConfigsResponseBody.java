// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListApplicationConfigsResponseBody extends TeaModel {
    /**
     * <p>The list of application configurations.</p>
     */
    @NameInMap("ApplicationConfigs")
    public java.util.List<ApplicationConfigs> applicationConfigs;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListApplicationConfigsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListApplicationConfigsResponseBody self = new ListApplicationConfigsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListApplicationConfigsResponseBody setApplicationConfigs(java.util.List<ApplicationConfigs> applicationConfigs) {
        this.applicationConfigs = applicationConfigs;
        return this;
    }
    public java.util.List<ApplicationConfigs> getApplicationConfigs() {
        return this.applicationConfigs;
    }

    public ListApplicationConfigsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListApplicationConfigsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListApplicationConfigsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListApplicationConfigsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ApplicationConfigs extends TeaModel {
        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>HDFS</p>
         */
        @NameInMap("ApplicationName")
        public String applicationName;

        /**
         * <p>The effective status of the configuration value.</p>
         * 
         * <strong>example:</strong>
         * <p>EFFECT</p>
         */
        @NameInMap("ConfigEffectState")
        public String configEffectState;

        /**
         * <p>The name of the configuration file.</p>
         * 
         * <strong>example:</strong>
         * <p>hdfs-site.xml</p>
         */
        @NameInMap("ConfigFileName")
        public String configFileName;

        /**
         * <p>The key of the configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>dfs.replication</p>
         */
        @NameInMap("ConfigItemKey")
        public String configItemKey;

        /**
         * <p>The value of the configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ConfigItemValue")
        public String configItemValue;

        /**
         * <p>The time when the configuration item was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>Indicates whether the configuration is custom.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Custom")
        public Boolean custom;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>dfs.replication description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The initial value.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("InitValue")
        public String initValue;

        /**
         * <p>The user who modified the configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>170906468757****</p>
         */
        @NameInMap("Modifier")
        public String modifier;

        /**
         * <p>The ID of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-d555335ced5****</p>
         */
        @NameInMap("NodeGroupId")
        public String nodeGroupId;

        /**
         * <p>The ID of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18y0ng3qqxog4mw****</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The time when the configuration item was updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static ApplicationConfigs build(java.util.Map<String, ?> map) throws Exception {
            ApplicationConfigs self = new ApplicationConfigs();
            return TeaModel.build(map, self);
        }

        public ApplicationConfigs setApplicationName(String applicationName) {
            this.applicationName = applicationName;
            return this;
        }
        public String getApplicationName() {
            return this.applicationName;
        }

        public ApplicationConfigs setConfigEffectState(String configEffectState) {
            this.configEffectState = configEffectState;
            return this;
        }
        public String getConfigEffectState() {
            return this.configEffectState;
        }

        public ApplicationConfigs setConfigFileName(String configFileName) {
            this.configFileName = configFileName;
            return this;
        }
        public String getConfigFileName() {
            return this.configFileName;
        }

        public ApplicationConfigs setConfigItemKey(String configItemKey) {
            this.configItemKey = configItemKey;
            return this;
        }
        public String getConfigItemKey() {
            return this.configItemKey;
        }

        public ApplicationConfigs setConfigItemValue(String configItemValue) {
            this.configItemValue = configItemValue;
            return this;
        }
        public String getConfigItemValue() {
            return this.configItemValue;
        }

        public ApplicationConfigs setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ApplicationConfigs setCustom(Boolean custom) {
            this.custom = custom;
            return this;
        }
        public Boolean getCustom() {
            return this.custom;
        }

        public ApplicationConfigs setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ApplicationConfigs setInitValue(String initValue) {
            this.initValue = initValue;
            return this;
        }
        public String getInitValue() {
            return this.initValue;
        }

        public ApplicationConfigs setModifier(String modifier) {
            this.modifier = modifier;
            return this;
        }
        public String getModifier() {
            return this.modifier;
        }

        public ApplicationConfigs setNodeGroupId(String nodeGroupId) {
            this.nodeGroupId = nodeGroupId;
            return this;
        }
        public String getNodeGroupId() {
            return this.nodeGroupId;
        }

        public ApplicationConfigs setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public ApplicationConfigs setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

}
