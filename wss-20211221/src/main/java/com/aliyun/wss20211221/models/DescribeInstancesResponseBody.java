// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221.models;

import com.aliyun.tea.*;

public class DescribeInstancesResponseBody extends TeaModel {
    /**
     * <p>The list of sold instances that match the query conditions.</p>
     */
    @NameInMap("Instances")
    public java.util.List<DescribeInstancesResponseBodyInstances> instances;

    /**
     * <p>The maximum number of entries to return per query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the paged query. Leave this parameter empty for the first query. For subsequent queries, pass the NextToken value returned in the previous response as is. Do not construct or decode the value.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAV3MpHK1AP0pfERHZN5pu6k=</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>72481C12-69AB-5CE1-8A35-A8EFA921****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstancesResponseBody self = new DescribeInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInstancesResponseBody setInstances(java.util.List<DescribeInstancesResponseBodyInstances> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<DescribeInstancesResponseBodyInstances> getInstances() {
        return this.instances;
    }

    public DescribeInstancesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeInstancesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeInstancesResponseBodyInstancesPropertyList extends TeaModel {
        /**
         * <p>The instance property name.</p>
         * 
         * <strong>example:</strong>
         * <p>regionId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The instance property value. This value corresponds to the Key in the same item.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeInstancesResponseBodyInstancesPropertyList build(java.util.Map<String, ?> map) throws Exception {
            DescribeInstancesResponseBodyInstancesPropertyList self = new DescribeInstancesResponseBodyInstancesPropertyList();
            return TeaModel.build(map, self);
        }

        public DescribeInstancesResponseBodyInstancesPropertyList setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeInstancesResponseBodyInstancesPropertyList setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeInstancesResponseBodyInstances extends TeaModel {
        /**
         * <p>The ID of the Alibaba Cloud account to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****</p>
         */
        @NameInMap("AliUid")
        public Long aliUid;

        /**
         * <p>The expiration time. The time is displayed in UTC. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01T00:00:00Z</p>
         */
        @NameInMap("ExpiredTime")
        public String expiredTime;

        /**
         * <p>The sold instance ID. This parameter is used to identify the purchased instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cp-0bw2ew49****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance specification identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd.graphics.xlarge</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The list of instance properties. Each item contains the property name Key and the property value Value.</p>
         */
        @NameInMap("PropertyList")
        public java.util.List<DescribeInstancesResponseBodyInstancesPropertyList> propertyList;

        /**
         * <p>The associated business resource ID. This parameter is used to distinguish from the sold instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-7w78ozhj****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The resource type. For example, CorePackage indicates a core-hour package. The value must be the same as the resource type of the target instance.</p>
         * 
         * <strong>example:</strong>
         * <p>CorePackage</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The effective time. The time is displayed in UTC. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-01T00:00:00Z</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li>NORMAL: Normal.</li>
         * <li>DELETED: Deleted.</li>
         * <li>PENDING: Pending activation.</li>
         * <li>EXPIRED: Expired.</li>
         * <li>ARCHIVED: Historical archived status.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The total metering quota of the instance. The unit is the same as that of UsedTime. CorePackage (core-hour package) is metered in core-seconds. For example, 360000 indicates 100 core-hours.</p>
         * 
         * <strong>example:</strong>
         * <p>360000</p>
         */
        @NameInMap("TotalTime")
        public Integer totalTime;

        /**
         * <p>The consumed metering quota of the instance. For CorePackage (core-hour package), the unit is core-seconds. Divide the value by 3600 to convert it to core-hours. For other resource types, read the value based on the corresponding metering standard.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UsedTime")
        public Integer usedTime;

        public static DescribeInstancesResponseBodyInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeInstancesResponseBodyInstances self = new DescribeInstancesResponseBodyInstances();
            return TeaModel.build(map, self);
        }

        public DescribeInstancesResponseBodyInstances setAliUid(Long aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public Long getAliUid() {
            return this.aliUid;
        }

        public DescribeInstancesResponseBodyInstances setExpiredTime(String expiredTime) {
            this.expiredTime = expiredTime;
            return this;
        }
        public String getExpiredTime() {
            return this.expiredTime;
        }

        public DescribeInstancesResponseBodyInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeInstancesResponseBodyInstances setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeInstancesResponseBodyInstances setPropertyList(java.util.List<DescribeInstancesResponseBodyInstancesPropertyList> propertyList) {
            this.propertyList = propertyList;
            return this;
        }
        public java.util.List<DescribeInstancesResponseBodyInstancesPropertyList> getPropertyList() {
            return this.propertyList;
        }

        public DescribeInstancesResponseBodyInstances setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public DescribeInstancesResponseBodyInstances setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public DescribeInstancesResponseBodyInstances setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public DescribeInstancesResponseBodyInstances setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public DescribeInstancesResponseBodyInstances setTotalTime(Integer totalTime) {
            this.totalTime = totalTime;
            return this;
        }
        public Integer getTotalTime() {
            return this.totalTime;
        }

        public DescribeInstancesResponseBodyInstances setUsedTime(Integer usedTime) {
            this.usedTime = usedTime;
            return this;
        }
        public Integer getUsedTime() {
            return this.usedTime;
        }

    }

}
