// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheTaskResponseBody extends TeaModel {
    /**
     * <p>The time when the task was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mmZ format.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-06-14T00:00Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The timestamp of the task creation time in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1718323200000</p>
     */
    @NameInMap("CreateTimestamp")
    public Long createTimestamp;

    /**
     * <p>The domain name refreshed by the task.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The list of cache refresh results returned by region.</p>
     */
    @NameInMap("FlushCacheResults")
    public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResults> flushCacheResults;

    /**
     * <p>The ID of the cache refresh instance to which the task belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>instance-123</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the cache refresh instance to which the task belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>updated-name</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The ISP refreshed by the task. A value of TELECOM indicates China Telecom.</p>
     * 
     * <strong>example:</strong>
     * <p>TELECOM</p>
     */
    @NameInMap("Isp")
    public String isp;

    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the cache refresh task.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The status of the task. Valid values: EXECUTING, SUCCESSFUL, and FAILED.</p>
     * 
     * <strong>example:</strong>
     * <p>EXECUTING</p>
     */
    @NameInMap("TaskStatus")
    public String taskStatus;

    public static DescribeIspFlushCacheTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheTaskResponseBody self = new DescribeIspFlushCacheTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheTaskResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeIspFlushCacheTaskResponseBody setCreateTimestamp(Long createTimestamp) {
        this.createTimestamp = createTimestamp;
        return this;
    }
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public DescribeIspFlushCacheTaskResponseBody setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeIspFlushCacheTaskResponseBody setFlushCacheResults(java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResults> flushCacheResults) {
        this.flushCacheResults = flushCacheResults;
        return this;
    }
    public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResults> getFlushCacheResults() {
        return this.flushCacheResults;
    }

    public DescribeIspFlushCacheTaskResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeIspFlushCacheTaskResponseBody setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public DescribeIspFlushCacheTaskResponseBody setIsp(String isp) {
        this.isp = isp;
        return this;
    }
    public String getIsp() {
        return this.isp;
    }

    public DescribeIspFlushCacheTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIspFlushCacheTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeIspFlushCacheTaskResponseBody setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }
    public String getTaskStatus() {
        return this.taskStatus;
    }

    public static class DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers extends TeaModel {
        /**
         * <p>The domain name of the DNS record.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the DNS record.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.1</p>
         */
        @NameInMap("Record")
        public String record;

        /**
         * <p>The TTL of the DNS record, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("Ttl")
        public Long ttl;

        /**
         * <p>The type of the DNS record, such as an A record.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers self = new DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers setRecord(String record) {
            this.record = record;
            return this;
        }
        public String getRecord() {
            return this.record;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers setTtl(Long ttl) {
            this.ttl = ttl;
            return this;
        }
        public Long getTtl() {
            return this.ttl;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes extends TeaModel {
        /**
         * <p>The list of DNS records returned by the DNS node.</p>
         */
        @NameInMap("Answers")
        public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers> answers;

        /**
         * <p>The IP address of the DNS node.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.1</p>
         */
        @NameInMap("NodeIp")
        public String nodeIp;

        /**
         * <p>The name of the ISP to which the DNS node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>China Telecom</p>
         */
        @NameInMap("SpName")
        public String spName;

        /**
         * <p>The cache refresh status of the DNS node.</p>
         * 
         * <strong>example:</strong>
         * <p>NOERROR</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes self = new DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes setAnswers(java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers> answers) {
            this.answers = answers;
            return this;
        }
        public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodesAnswers> getAnswers() {
            return this.answers;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes setNodeIp(String nodeIp) {
            this.nodeIp = nodeIp;
            return this;
        }
        public String getNodeIp() {
            return this.nodeIp;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes setSpName(String spName) {
            this.spName = spName;
            return this;
        }
        public String getSpName() {
            return this.spName;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeIspFlushCacheTaskResponseBodyFlushCacheResults extends TeaModel {
        /**
         * <p>The list of DNS node refresh results in the region.</p>
         */
        @NameInMap("DnsNodes")
        public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes> dnsNodes;

        /**
         * <p>The province to which the DNS node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang Province</p>
         */
        @NameInMap("Province")
        public String province;

        public static DescribeIspFlushCacheTaskResponseBodyFlushCacheResults build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheTaskResponseBodyFlushCacheResults self = new DescribeIspFlushCacheTaskResponseBodyFlushCacheResults();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResults setDnsNodes(java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes> dnsNodes) {
            this.dnsNodes = dnsNodes;
            return this;
        }
        public java.util.List<DescribeIspFlushCacheTaskResponseBodyFlushCacheResultsDnsNodes> getDnsNodes() {
            return this.dnsNodes;
        }

        public DescribeIspFlushCacheTaskResponseBodyFlushCacheResults setProvince(String province) {
            this.province = province;
            return this;
        }
        public String getProvince() {
            return this.province;
        }

    }

}
