// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class ListInstancesResponseBody extends TeaModel {
    /**
     * <p>The array of instances.</p>
     */
    @NameInMap("Instances")
    public java.util.List<ListInstancesResponseBodyInstances> instances;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A8AED3C8-F57B-5D71-9A34-4A170287533F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesResponseBody self = new ListInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListInstancesResponseBody setInstances(java.util.List<ListInstancesResponseBodyInstances> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<ListInstancesResponseBodyInstances> getInstances() {
        return this.instances;
    }

    public ListInstancesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListInstancesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListInstancesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListInstancesResponseBodyInstances extends TeaModel {
        /**
         * <p>The list of available operations for the instance.</p>
         */
        @NameInMap("ApplicableOperations")
        public java.util.List<String> applicableOperations;

        /**
         * <p>The concurrency.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Concurrency")
        public Long concurrency;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1658202465000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test instance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dc437bba-5a25-4bbc-b4c2-f268864bebb5</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The configured concurrency upper limit for the navigation instance. The value equals the sum of the guaranteed concurrency, valid subscribed shared concurrency, and valid hybrid shared concurrency. This value does not represent the real-time remaining concurrency. If the upper-level concurrency configuration is insufficient to cover the configured guaranteed concurrency, this parameter returns -1.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("MaxAvailableConcurrency")
        public Long maxAvailableConcurrency;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1582266750353</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The operator.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("ModifyUserName")
        public String modifyUserName;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>Test instance</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The JSON string of large language model service parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;agentId&quot;:&quot;1213503&quot;,&quot;isCCCAgent&quot;:&quot;true&quot;,&quot;agentKey&quot;:&quot;107e04a7519243eb83c9b549ea3b6829_p_ccc_public&quot;}</p>
         */
        @NameInMap("NluServiceParamsJson")
        public String nluServiceParamsJson;

        /**
         * <p>The list of inbound numbers.</p>
         */
        @NameInMap("Numbers")
        public java.util.List<String> numbers;

        /**
         * <p>Specifies whether the navigation instance is allowed to use the subscribed shared concurrency of the associated Cloud Call Center instance. A value of true indicates that the navigation instance is allowed to use the shared concurrency. A value of false indicates that the navigation instance does not use the shared concurrency.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SharedConcurrencyEnabled")
        public Boolean sharedConcurrencyEnabled;

        /**
         * <p>Specifies whether the navigation instance is allowed to use the hybrid billing shared concurrency. This parameter returns true only when the tenant uses the hybrid billing mode and both the associated Cloud Call Center instance and the navigation instance have hybrid sharing enabled. Otherwise, this parameter returns false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SharedHybridConcurrencyEnabled")
        public Boolean sharedHybridConcurrencyEnabled;

        /**
         * <p>The instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>Published</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The instance ID. If UnionSource is set to CCC, this parameter indicates the ID of the Cloud Call Center instance.</p>
         * 
         * <strong>example:</strong>
         * <p>zhyl</p>
         */
        @NameInMap("UnionInstanceId")
        public String unionInstanceId;

        /**
         * <p>The source. Valid values:</p>
         * <ul>
         * <li>CCC: Cloud Call Center.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CCC</p>
         */
        @NameInMap("UnionSource")
        public String unionSource;

        public static ListInstancesResponseBodyInstances build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyInstances self = new ListInstancesResponseBodyInstances();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyInstances setApplicableOperations(java.util.List<String> applicableOperations) {
            this.applicableOperations = applicableOperations;
            return this;
        }
        public java.util.List<String> getApplicableOperations() {
            return this.applicableOperations;
        }

        public ListInstancesResponseBodyInstances setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public ListInstancesResponseBodyInstances setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListInstancesResponseBodyInstances setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListInstancesResponseBodyInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListInstancesResponseBodyInstances setMaxAvailableConcurrency(Long maxAvailableConcurrency) {
            this.maxAvailableConcurrency = maxAvailableConcurrency;
            return this;
        }
        public Long getMaxAvailableConcurrency() {
            return this.maxAvailableConcurrency;
        }

        public ListInstancesResponseBodyInstances setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListInstancesResponseBodyInstances setModifyUserName(String modifyUserName) {
            this.modifyUserName = modifyUserName;
            return this;
        }
        public String getModifyUserName() {
            return this.modifyUserName;
        }

        public ListInstancesResponseBodyInstances setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListInstancesResponseBodyInstances setNluServiceParamsJson(String nluServiceParamsJson) {
            this.nluServiceParamsJson = nluServiceParamsJson;
            return this;
        }
        public String getNluServiceParamsJson() {
            return this.nluServiceParamsJson;
        }

        public ListInstancesResponseBodyInstances setNumbers(java.util.List<String> numbers) {
            this.numbers = numbers;
            return this;
        }
        public java.util.List<String> getNumbers() {
            return this.numbers;
        }

        public ListInstancesResponseBodyInstances setSharedConcurrencyEnabled(Boolean sharedConcurrencyEnabled) {
            this.sharedConcurrencyEnabled = sharedConcurrencyEnabled;
            return this;
        }
        public Boolean getSharedConcurrencyEnabled() {
            return this.sharedConcurrencyEnabled;
        }

        public ListInstancesResponseBodyInstances setSharedHybridConcurrencyEnabled(Boolean sharedHybridConcurrencyEnabled) {
            this.sharedHybridConcurrencyEnabled = sharedHybridConcurrencyEnabled;
            return this;
        }
        public Boolean getSharedHybridConcurrencyEnabled() {
            return this.sharedHybridConcurrencyEnabled;
        }

        public ListInstancesResponseBodyInstances setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListInstancesResponseBodyInstances setUnionInstanceId(String unionInstanceId) {
            this.unionInstanceId = unionInstanceId;
            return this;
        }
        public String getUnionInstanceId() {
            return this.unionInstanceId;
        }

        public ListInstancesResponseBodyInstances setUnionSource(String unionSource) {
            this.unionSource = unionSource;
            return this;
        }
        public String getUnionSource() {
            return this.unionSource;
        }

    }

}
