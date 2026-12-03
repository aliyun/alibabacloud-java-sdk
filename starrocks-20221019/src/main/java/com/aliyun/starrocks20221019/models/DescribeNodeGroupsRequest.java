// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class DescribeNodeGroupsRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c-718fb04c7112****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>Specifies whether to query the IDs of storage volumes bound to a specified KV compute group. This parameter takes effect only when a single KV compute group is specified in NodeGroupIds.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeStorageVolumeIds")
    public Boolean includeStorageVolumeIds;

    /**
     * <p>The page number for paging. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for paging. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The compute group type. Valid values:</p>
     * <ul>
     * <li>FE</li>
     * <li>BE</li>
     * <li>CN</li>
     * <li>OBSERVER</li>
     * <li>AGENT</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FE</p>
     */
    @NameInMap("componentType")
    public String componentType;

    /**
     * <p><strong>[Deprecated]</strong> The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The list of compute group IDs to query.</p>
     */
    @NameInMap("nodeGroupIds")
    public java.util.List<String> nodeGroupIds;

    /**
     * <p>The compute group name.</p>
     * 
     * <strong>example:</strong>
     * <p>ng_1</p>
     */
    @NameInMap("nodeGroupName")
    public String nodeGroupName;

    /**
     * <p>The compute group status. Valid values:</p>
     * <ul>
     * <li>UNPAID: Unpaid.</li>
     * <li>PAID: Paid.</li>
     * <li>CREATING_FAILED: Creation failed.</li>
     * <li>CREATING: Creating.</li>
     * <li>RUNNING: Running.</li>
     * <li>MODIFYING_CONFIG: Modifying configurations.</li>
     * <li>MODIFYING_TIMEZONE: Modifying the time zone.</li>
     * <li>ELASTIC_SCALING_OUT: Elastically scaling out.</li>
     * <li>ELASTIC_SCALING_IN: Elastically scaling in.</li>
     * <li>SCALING_OUT: Scaling out.</li>
     * <li>RESTARTING: Restarting.</li>
     * <li>SCALING_IN: Scaling in.</li>
     * <li>SCALING_UP: Scaling up.</li>
     * <li>SCALING_DOWN: Scaling down.</li>
     * <li>UPGRADING: Upgrading.</li>
     * <li>ENABLE_PUBLIC_NETWORK: Enabling public network access.</li>
     * <li>DISABLE_PUBLIC_NETWORK: Disabling public network access.</li>
     * <li>SWITCH_AZ: Switching zones.</li>
     * <li>DISABLE: Disabled.</li>
     * <li>DELETING: Deleting.</li>
     * <li>DELETED: Deleted.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("tags")
    public java.util.List<DescribeNodeGroupsRequestTags> tags;

    public static DescribeNodeGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeNodeGroupsRequest self = new DescribeNodeGroupsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeNodeGroupsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DescribeNodeGroupsRequest setIncludeStorageVolumeIds(Boolean includeStorageVolumeIds) {
        this.includeStorageVolumeIds = includeStorageVolumeIds;
        return this;
    }
    public Boolean getIncludeStorageVolumeIds() {
        return this.includeStorageVolumeIds;
    }

    public DescribeNodeGroupsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeNodeGroupsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeNodeGroupsRequest setComponentType(String componentType) {
        this.componentType = componentType;
        return this;
    }
    public String getComponentType() {
        return this.componentType;
    }

    public DescribeNodeGroupsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeNodeGroupsRequest setNodeGroupIds(java.util.List<String> nodeGroupIds) {
        this.nodeGroupIds = nodeGroupIds;
        return this;
    }
    public java.util.List<String> getNodeGroupIds() {
        return this.nodeGroupIds;
    }

    public DescribeNodeGroupsRequest setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public DescribeNodeGroupsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeNodeGroupsRequest setTags(java.util.List<DescribeNodeGroupsRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<DescribeNodeGroupsRequestTags> getTags() {
        return this.tags;
    }

    public static class DescribeNodeGroupsRequestTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>k1</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("value")
        public String value;

        public static DescribeNodeGroupsRequestTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeGroupsRequestTags self = new DescribeNodeGroupsRequestTags();
            return TeaModel.build(map, self);
        }

        public DescribeNodeGroupsRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeNodeGroupsRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
