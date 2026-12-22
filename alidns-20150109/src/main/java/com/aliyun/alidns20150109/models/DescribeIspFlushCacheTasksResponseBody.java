// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheTasksResponseBody extends TeaModel {
    /**
     * <p>The list of cache refresh tasks that match the query conditions.</p>
     */
    @NameInMap("IspFlushCacheTasks")
    public java.util.List<DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks> ispFlushCacheTasks;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that match the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalItems")
    public Integer totalItems;

    /**
     * <p>The total number of pages that match the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPages")
    public Integer totalPages;

    public static DescribeIspFlushCacheTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheTasksResponseBody self = new DescribeIspFlushCacheTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheTasksResponseBody setIspFlushCacheTasks(java.util.List<DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks> ispFlushCacheTasks) {
        this.ispFlushCacheTasks = ispFlushCacheTasks;
        return this;
    }
    public java.util.List<DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks> getIspFlushCacheTasks() {
        return this.ispFlushCacheTasks;
    }

    public DescribeIspFlushCacheTasksResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIspFlushCacheTasksResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeIspFlushCacheTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIspFlushCacheTasksResponseBody setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
        return this;
    }
    public Integer getTotalItems() {
        return this.totalItems;
    }

    public DescribeIspFlushCacheTasksResponseBody setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
        return this;
    }
    public Integer getTotalPages() {
        return this.totalPages;
    }

    public static class DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks extends TeaModel {
        /**
         * <p>The time when the task was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14T00:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The timestamp when the task was created, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1718323200000</p>
         */
        @NameInMap("CreateTimestamp")
        public Long createTimestamp;

        /**
         * <p>The domain name that is refreshed by the task.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("DomainName")
        public String domainName;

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

        public static DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks self = new DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }
        public String getDomainName() {
            return this.domainName;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public DescribeIspFlushCacheTasksResponseBodyIspFlushCacheTasks setTaskStatus(String taskStatus) {
            this.taskStatus = taskStatus;
            return this;
        }
        public String getTaskStatus() {
            return this.taskStatus;
        }

    }

}
