// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeIntelligentGuardTaskInstanceResponseBody extends TeaModel {
    /**
     * <p>The business status code. The value is <code>200</code> if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of instances protected by the intelligent protection task returned on the current page. Each record contains the instance information and the task status for each protection type.</p>
     */
    @NameInMap("Data")
    public java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyData> data;

    /**
     * <p>The message returned by the API. The value is <code>success</code> if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The page number returned in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned per page in the current query. The instance IDs are deduplicated.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>a53b79dc-b3fd-4f70-825d-d4421038234b</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the query is successful. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of instances that meet the filter conditions. The instance IDs are deduplicated.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Total")
    public Integer total;

    public static DescribeIntelligentGuardTaskInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentGuardTaskInstanceResponseBody self = new DescribeIntelligentGuardTaskInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setData(java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyData> getData() {
        return this.data;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeIntelligentGuardTaskInstanceResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus extends TeaModel {
        /**
         * <p>The identifier of the protection type corresponding to the status record.</p>
         * 
         * <strong>example:</strong>
         * <p>NetOutRatePercentageRaise</p>
         */
        @NameInMap("GuardType")
        public String guardType;

        /**
         * <p>The ID of the downstream protection job corresponding to the protection type.</p>
         * 
         * <strong>example:</strong>
         * <p>123ab4c56d789e012f34ab567cdefa8b</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The task status of the protection type. A value of <code>running</code> indicates that the task is running, <code>stop</code> indicates that the task is stopped, and <code>fail</code> indicates that the task failed.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus self = new DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus();
            return TeaModel.build(map, self);
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus setGuardType(String guardType) {
            this.guardType = guardType;
            return this;
        }
        public String getGuardType() {
            return this.guardType;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeIntelligentGuardTaskInstanceResponseBodyData extends TeaModel {
        /**
         * <p>The category of the Alibaba Cloud service to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>eip</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The description of the instance recorded when the instance is added to the intelligent protection task.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic IP address for the service entry point</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The list of protection statuses for the instance under the task. Each item corresponds to a protection type.</p>
         */
        @NameInMap("GuardStatus")
        public java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus> guardStatus;

        /**
         * <p>The ID of the instance protected by the intelligent protection task.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-bp1example00000000000</p>
         */
        @NameInMap("Instance")
        public String instance;

        /**
         * <p>The ID of the region where the instance resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The ID (UUID) of the intelligent protection task to which the instance belongs. You can use this value as the <code>TaskId</code> in a query request.</p>
         * 
         * <strong>example:</strong>
         * <p>2fdcdb67-1d4c-4182-b5fe-0c13bb870ec4</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static DescribeIntelligentGuardTaskInstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeIntelligentGuardTaskInstanceResponseBodyData self = new DescribeIntelligentGuardTaskInstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setGuardStatus(java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus> guardStatus) {
            this.guardStatus = guardStatus;
            return this;
        }
        public java.util.List<DescribeIntelligentGuardTaskInstanceResponseBodyDataGuardStatus> getGuardStatus() {
            return this.guardStatus;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setInstance(String instance) {
            this.instance = instance;
            return this;
        }
        public String getInstance() {
            return this.instance;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
