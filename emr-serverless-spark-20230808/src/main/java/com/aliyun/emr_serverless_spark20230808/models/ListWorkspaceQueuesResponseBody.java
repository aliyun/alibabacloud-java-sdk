// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class ListWorkspaceQueuesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records returned per request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The list of queues.</p>
     */
    @NameInMap("queues")
    public java.util.List<ListWorkspaceQueuesResponseBodyQueues> queues;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListWorkspaceQueuesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceQueuesResponseBody self = new ListWorkspaceQueuesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceQueuesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceQueuesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListWorkspaceQueuesResponseBody setQueues(java.util.List<ListWorkspaceQueuesResponseBodyQueues> queues) {
        this.queues = queues;
        return this;
    }
    public java.util.List<ListWorkspaceQueuesResponseBodyQueues> getQueues() {
        return this.queues;
    }

    public ListWorkspaceQueuesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWorkspaceQueuesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListWorkspaceQueuesResponseBodyQueuesAllowActions extends TeaModel {
        /**
         * <p>The ARN of the action.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:emr::workspaceId:action/create_queue</p>
         */
        @NameInMap("actionArn")
        public String actionArn;

        /**
         * <p>The name of the permission.</p>
         * 
         * <strong>example:</strong>
         * <p>view</p>
         */
        @NameInMap("actionName")
        public String actionName;

        /**
         * <p>The list of dependencies for the action.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;view&quot;]</p>
         */
        @NameInMap("dependencies")
        public java.util.List<String> dependencies;

        /**
         * <p>The description of the action.</p>
         * 
         * <strong>example:</strong>
         * <p>File directory traversal and file browsing</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the permission.</p>
         * 
         * <strong>example:</strong>
         * <p>File directory traversal and file browsing</p>
         */
        @NameInMap("displayName")
        public String displayName;

        public static ListWorkspaceQueuesResponseBodyQueuesAllowActions build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceQueuesResponseBodyQueuesAllowActions self = new ListWorkspaceQueuesResponseBodyQueuesAllowActions();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceQueuesResponseBodyQueuesAllowActions setActionArn(String actionArn) {
            this.actionArn = actionArn;
            return this;
        }
        public String getActionArn() {
            return this.actionArn;
        }

        public ListWorkspaceQueuesResponseBodyQueuesAllowActions setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public ListWorkspaceQueuesResponseBodyQueuesAllowActions setDependencies(java.util.List<String> dependencies) {
            this.dependencies = dependencies;
            return this;
        }
        public java.util.List<String> getDependencies() {
            return this.dependencies;
        }

        public ListWorkspaceQueuesResponseBodyQueuesAllowActions setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListWorkspaceQueuesResponseBodyQueuesAllowActions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

    }

    public static class ListWorkspaceQueuesResponseBodyQueues extends TeaModel {
        /**
         * <p>The list of allowed operations for the queue.</p>
         */
        @NameInMap("allowActions")
        public java.util.List<ListWorkspaceQueuesResponseBodyQueuesAllowActions> allowActions;

        /**
         * <p>The time when the workspace was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684115879955</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The UID of the user who created the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>237109</p>
         */
        @NameInMap("creator")
        public String creator;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test queue</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The list of environment types for the queue.</p>
         */
        @NameInMap("environments")
        public java.util.List<String> environments;

        /**
         * <p>Specifies whether the queue is exclusive. The value is true if the user has declared exclusivity and minResource.cpu is greater than or equal to 1. Otherwise, the value is false. Existing queues created before version 1.23.1 do not have exclusivity declarations and always return false. The actual reserved capacity is subject to minResource.cpu.</p>
         */
        @NameInMap("exclusive")
        public Boolean exclusive;

        /**
         * <p>The number of GPU machines.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("gpuMachineNum")
        public Integer gpuMachineNum;

        /**
         * <p>The list of GPU instance types.</p>
         */
        @NameInMap("gpuSpec")
        public java.util.List<String> gpuSpec;

        /**
         * <p>The ID of the resource instance associated with the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>i-resource-****</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The maximum resource capacity of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cpu&quot;: &quot;2&quot;,&quot;memory&quot;: &quot;2Gi&quot;}</p>
         */
        @NameInMap("maxResource")
        public String maxResource;

        /**
         * <p>The minimum resource capacity of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cpu&quot;: &quot;2&quot;,&quot;memory&quot;: &quot;2Gi&quot;}</p>
         */
        @NameInMap("minResource")
        public String minResource;

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: pay-as-you-go</li>
         * <li>Pre: subscription</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        @NameInMap("paymentType")
        public String paymentType;

        /**
         * <p>Specifies whether resource prefetching is performed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("preheat")
        public Boolean preheat;

        /**
         * <p>The labels of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>dev_queue</p>
         */
        @NameInMap("properties")
        public String properties;

        /**
         * <p>The category of the queue, such as CPU or GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU</p>
         */
        @NameInMap("queueCategory")
        public String queueCategory;

        /**
         * <p>The name of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>dev_queue</p>
         */
        @NameInMap("queueName")
        public String queueName;

        /**
         * <p>The architecture of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;arch&quot;: &quot;x86&quot;}</p>
         */
        @NameInMap("queueScope")
        public String queueScope;

        /**
         * <p>The status of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("queueStatus")
        public String queueStatus;

        /**
         * <p>The type of the queue. Valid values:</p>
         * <ul>
         * <li>instance: single task type</li>
         * <li>instanceChildren: parent task type</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>instance</p>
         */
        @NameInMap("queueType")
        public String queueType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The used resource capacity of the queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cpu&quot;: &quot;2&quot;,&quot;memory&quot;: &quot;2Gi&quot;}</p>
         */
        @NameInMap("usedResource")
        public String usedResource;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>w-1234abcd</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static ListWorkspaceQueuesResponseBodyQueues build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceQueuesResponseBodyQueues self = new ListWorkspaceQueuesResponseBodyQueues();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceQueuesResponseBodyQueues setAllowActions(java.util.List<ListWorkspaceQueuesResponseBodyQueuesAllowActions> allowActions) {
            this.allowActions = allowActions;
            return this;
        }
        public java.util.List<ListWorkspaceQueuesResponseBodyQueuesAllowActions> getAllowActions() {
            return this.allowActions;
        }

        public ListWorkspaceQueuesResponseBodyQueues setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListWorkspaceQueuesResponseBodyQueues setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public ListWorkspaceQueuesResponseBodyQueues setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListWorkspaceQueuesResponseBodyQueues setEnvironments(java.util.List<String> environments) {
            this.environments = environments;
            return this;
        }
        public java.util.List<String> getEnvironments() {
            return this.environments;
        }

        public ListWorkspaceQueuesResponseBodyQueues setExclusive(Boolean exclusive) {
            this.exclusive = exclusive;
            return this;
        }
        public Boolean getExclusive() {
            return this.exclusive;
        }

        public ListWorkspaceQueuesResponseBodyQueues setGpuMachineNum(Integer gpuMachineNum) {
            this.gpuMachineNum = gpuMachineNum;
            return this;
        }
        public Integer getGpuMachineNum() {
            return this.gpuMachineNum;
        }

        public ListWorkspaceQueuesResponseBodyQueues setGpuSpec(java.util.List<String> gpuSpec) {
            this.gpuSpec = gpuSpec;
            return this;
        }
        public java.util.List<String> getGpuSpec() {
            return this.gpuSpec;
        }

        public ListWorkspaceQueuesResponseBodyQueues setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListWorkspaceQueuesResponseBodyQueues setMaxResource(String maxResource) {
            this.maxResource = maxResource;
            return this;
        }
        public String getMaxResource() {
            return this.maxResource;
        }

        public ListWorkspaceQueuesResponseBodyQueues setMinResource(String minResource) {
            this.minResource = minResource;
            return this;
        }
        public String getMinResource() {
            return this.minResource;
        }

        public ListWorkspaceQueuesResponseBodyQueues setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

        public ListWorkspaceQueuesResponseBodyQueues setPreheat(Boolean preheat) {
            this.preheat = preheat;
            return this;
        }
        public Boolean getPreheat() {
            return this.preheat;
        }

        public ListWorkspaceQueuesResponseBodyQueues setProperties(String properties) {
            this.properties = properties;
            return this;
        }
        public String getProperties() {
            return this.properties;
        }

        public ListWorkspaceQueuesResponseBodyQueues setQueueCategory(String queueCategory) {
            this.queueCategory = queueCategory;
            return this;
        }
        public String getQueueCategory() {
            return this.queueCategory;
        }

        public ListWorkspaceQueuesResponseBodyQueues setQueueName(String queueName) {
            this.queueName = queueName;
            return this;
        }
        public String getQueueName() {
            return this.queueName;
        }

        public ListWorkspaceQueuesResponseBodyQueues setQueueScope(String queueScope) {
            this.queueScope = queueScope;
            return this;
        }
        public String getQueueScope() {
            return this.queueScope;
        }

        public ListWorkspaceQueuesResponseBodyQueues setQueueStatus(String queueStatus) {
            this.queueStatus = queueStatus;
            return this;
        }
        public String getQueueStatus() {
            return this.queueStatus;
        }

        public ListWorkspaceQueuesResponseBodyQueues setQueueType(String queueType) {
            this.queueType = queueType;
            return this;
        }
        public String getQueueType() {
            return this.queueType;
        }

        public ListWorkspaceQueuesResponseBodyQueues setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListWorkspaceQueuesResponseBodyQueues setUsedResource(String usedResource) {
            this.usedResource = usedResource;
            return this;
        }
        public String getUsedResource() {
            return this.usedResource;
        }

        public ListWorkspaceQueuesResponseBodyQueues setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
