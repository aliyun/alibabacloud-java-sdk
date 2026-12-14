// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeRestoreJobs2Request extends TeaModel {
    /**
     * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("Edition")
    public String edition;

    /**
     * <p>The key-value pairs in the query filter.</p>
     */
    @NameInMap("Filters")
    public java.util.List<DescribeRestoreJobs2RequestFilters> filters;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Minimum value: 1. Maximum value: 99. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The type of the restore job. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: Restores data to ECS files.</li>
     * <li><strong>OSS</strong>: Restores data to Alibaba Cloud OSS.</li>
     * <li><strong>NAS</strong>: Restores data to Alibaba Cloud NAS.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: Restores data to Cloud Paralleled File System (CPFS) by using an agent.</li>
     * <li><strong>OTS_TABLE</strong>: Restores data to Alibaba Cloud Tablestore.</li>
     * <li><strong>UDM_ECS_ROLLBACK</strong>: Restores data to an Alibaba Cloud ECS instance.</li>
     * <li><strong>CPFS</strong>: Restores data to CPFS without using an agent.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("RestoreType")
    public String restoreType;

    public static DescribeRestoreJobs2Request build(java.util.Map<String, ?> map) throws Exception {
        DescribeRestoreJobs2Request self = new DescribeRestoreJobs2Request();
        return TeaModel.build(map, self);
    }

    public DescribeRestoreJobs2Request setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public DescribeRestoreJobs2Request setFilters(java.util.List<DescribeRestoreJobs2RequestFilters> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<DescribeRestoreJobs2RequestFilters> getFilters() {
        return this.filters;
    }

    public DescribeRestoreJobs2Request setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeRestoreJobs2Request setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeRestoreJobs2Request setRestoreType(String restoreType) {
        this.restoreType = restoreType;
        return this;
    }
    public String getRestoreType() {
        return this.restoreType;
    }

    public static class DescribeRestoreJobs2RequestFilters extends TeaModel {
        /**
         * <p>The key in the query filter. Valid values:</p>
         * <ul>
         * <li><strong>RegionId</strong>: The region ID.</li>
         * <li><strong>PlanId</strong>: Instance ID of the backup plan.</li>
         * <li><strong>JobId</strong>: Instance ID of the backup job.</li>
         * <li><strong>VaultId</strong>: Instance ID of the backup vault.</li>
         * <li><strong>InstanceId</strong>: Instance ID of the ECS instance.</li>
         * <li><strong>Bucket</strong>: The name of the OSS bucket.</li>
         * <li><strong>FileSystemId</strong>: Instance ID of the file system.</li>
         * <li><strong>Status</strong>: The status of the job.</li>
         * <li><strong>CompleteTime</strong>: The completion time of the job.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VaultId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The matching operator. Default value: IN. This parameter specifies the matching operator for the key and value in the filter. Valid values:</p>
         * <ul>
         * <li><strong>EQUAL</strong>: Equal to.</li>
         * <li><strong>NOT_EQUAL</strong>: Not equal to.</li>
         * <li><strong>GREATER_THAN</strong>: Greater than.</li>
         * <li><strong>GREATER_THAN_OR_EQUAL</strong>: Greater than or equal to.</li>
         * <li><strong>LESS_THAN</strong>: Less than.</li>
         * <li><strong>LESS_THAN_OR_EQUAL</strong>: Less than or equal to.</li>
         * <li><strong>BETWEEN</strong>: Between. The value is a JSON array in the <code>[lower bound, upper bound]</code> format.</li>
         * <li><strong>IN</strong>: In. The value is an array.</li>
         * </ul>
         * <blockquote>
         * <p>When you use <strong>CompleteTime</strong> as the key, the IN operator is not supported.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The values to match in the query filter.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static DescribeRestoreJobs2RequestFilters build(java.util.Map<String, ?> map) throws Exception {
            DescribeRestoreJobs2RequestFilters self = new DescribeRestoreJobs2RequestFilters();
            return TeaModel.build(map, self);
        }

        public DescribeRestoreJobs2RequestFilters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeRestoreJobs2RequestFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public DescribeRestoreJobs2RequestFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
