// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class DescribeElasticPlanJobsResponseBody extends TeaModel {
    /**
     * <p>The list of jobs.</p>
     */
    @NameInMap("Jobs")
    public java.util.List<DescribeElasticPlanJobsResponseBodyJobs> jobs;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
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
     * <p>A5C433C2-001F-58E3-99F5-3274C14DF8BD</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of jobs.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeElasticPlanJobsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeElasticPlanJobsResponseBody self = new DescribeElasticPlanJobsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeElasticPlanJobsResponseBody setJobs(java.util.List<DescribeElasticPlanJobsResponseBodyJobs> jobs) {
        this.jobs = jobs;
        return this;
    }
    public java.util.List<DescribeElasticPlanJobsResponseBodyJobs> getJobs() {
        return this.jobs;
    }

    public DescribeElasticPlanJobsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeElasticPlanJobsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeElasticPlanJobsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeElasticPlanJobsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeElasticPlanJobsResponseBodyJobs extends TeaModel {
        /**
         * <p>The elastic resources.</p>
         * <blockquote>
         * <ul>
         * <li>If Type is set to EXECUTOR, this parameter indicates the elastic resources of the current resource group.</li>
         * <li>If Type is set to WORKER, this parameter indicates the total elastic storage resources of the current cluster.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>16ACU</p>
         */
        @NameInMap("ElasticAcu")
        public String elasticAcu;

        /**
         * <p>The name of the elastic plan.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("ElasticPlanName")
        public String elasticPlanName;

        /**
         * <p>The end time of the job.</p>
         * <blockquote>
         * <p>The time is in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-01-01T12:01:00Z</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The number of instances.</p>
         * <blockquote>
         * <ul>
         * <li>If Type is set to EXECUTOR, this parameter indicates the current number of compute nodes.</li>
         * <li>If Type is set to WORKER, this parameter indicates the number of storage replica sets in the current cluster.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("InstanceSize")
        public Integer instanceSize;

        /**
         * <p>The reserved resources.</p>
         * <blockquote>
         * <ul>
         * <li>If Type is set to EXECUTOR, this parameter indicates the reserved resources of the current resource group.</li>
         * <li>If Type is set to WORKER, this parameter indicates the total reserved storage resources of the current cluster.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>16ACU</p>
         */
        @NameInMap("ReserveAcu")
        public String reserveAcu;

        /**
         * <p>The name of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("ResourceGroupName")
        public String resourceGroupName;

        /**
         * <p>The start time of the job.</p>
         * <blockquote>
         * <p>The time is in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-01-01T11:01:00Z</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The job status. Valid values:</p>
         * <ul>
         * <li>RUNNING: The job is running.</li>
         * <li>SUCCESSFUL: The job succeeded.</li>
         * <li>FAILED: The job failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESSFUL</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>32ACU</p>
         */
        @NameInMap("TargetSize")
        public String targetSize;

        /**
         * <p>The total resources.</p>
         * <blockquote>
         * <ul>
         * <li>If Type is set to EXECUTOR, this parameter indicates the total compute resources of the resource group.</li>
         * <li>If Type is set to WORKER, this parameter indicates the total storage resources of the cluster.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>32ACU</p>
         */
        @NameInMap("TotalAcu")
        public String totalAcu;

        /**
         * <p>The elastic plan job type. Valid values:</p>
         * <ul>
         * <li>EXECUTORE: The Interactive resource group type, which is the compute resource type.</li>
         * <li>WORKER: The storage acceleration service (EIU).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EXECUTOR</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeElasticPlanJobsResponseBodyJobs build(java.util.Map<String, ?> map) throws Exception {
            DescribeElasticPlanJobsResponseBodyJobs self = new DescribeElasticPlanJobsResponseBodyJobs();
            return TeaModel.build(map, self);
        }

        public DescribeElasticPlanJobsResponseBodyJobs setElasticAcu(String elasticAcu) {
            this.elasticAcu = elasticAcu;
            return this;
        }
        public String getElasticAcu() {
            return this.elasticAcu;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setElasticPlanName(String elasticPlanName) {
            this.elasticPlanName = elasticPlanName;
            return this;
        }
        public String getElasticPlanName() {
            return this.elasticPlanName;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setInstanceSize(Integer instanceSize) {
            this.instanceSize = instanceSize;
            return this;
        }
        public Integer getInstanceSize() {
            return this.instanceSize;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setReserveAcu(String reserveAcu) {
            this.reserveAcu = reserveAcu;
            return this;
        }
        public String getReserveAcu() {
            return this.reserveAcu;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setResourceGroupName(String resourceGroupName) {
            this.resourceGroupName = resourceGroupName;
            return this;
        }
        public String getResourceGroupName() {
            return this.resourceGroupName;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setTargetSize(String targetSize) {
            this.targetSize = targetSize;
            return this;
        }
        public String getTargetSize() {
            return this.targetSize;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setTotalAcu(String totalAcu) {
            this.totalAcu = totalAcu;
            return this;
        }
        public String getTotalAcu() {
            return this.totalAcu;
        }

        public DescribeElasticPlanJobsResponseBodyJobs setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
