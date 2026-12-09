// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeBackupJobs2Request extends TeaModel {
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
    public java.util.List<DescribeBackupJobs2RequestFilters> filters;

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
     * <p>The sort direction. Valid values:</p>
     * <ul>
     * <li><strong>ASCEND</strong>: Ascending order.</li>
     * <li><strong>DESCEND</strong>: Descending order. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DESCEND</p>
     */
    @NameInMap("SortDirection")
    public String sortDirection;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: ECS File Backup.</li>
     * <li><strong>OSS</strong>: Alibaba Cloud OSS.</li>
     * <li><strong>NAS</strong>: Alibaba Cloud NAS.</li>
     * <li><strong>OTS</strong>: Alibaba Cloud OTS.</li>
     * <li><strong>UDM_ECS</strong>: ECS instances.</li>
     * <li><strong>UDM_ECS_DISK</strong>: Cloud disk backup sub-nodes for ECS instance backups.</li>
     * <li><strong>COMMON_NAS</strong>: General NAS data sources, including archive NAS data sources and on-premises NAS data sources. You must use the Values parameter of Filters to specify the data source type.</li>
     * <li><strong>File</strong>: On-premises File Backup.</li>
     * <li><strong>SYNC</strong>: Data synchronization.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: CPFS backup with agents.</li>
     * <li><strong>CPFS</strong>: Agentless CPFS backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static DescribeBackupJobs2Request build(java.util.Map<String, ?> map) throws Exception {
        DescribeBackupJobs2Request self = new DescribeBackupJobs2Request();
        return TeaModel.build(map, self);
    }

    public DescribeBackupJobs2Request setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public DescribeBackupJobs2Request setFilters(java.util.List<DescribeBackupJobs2RequestFilters> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<DescribeBackupJobs2RequestFilters> getFilters() {
        return this.filters;
    }

    public DescribeBackupJobs2Request setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeBackupJobs2Request setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeBackupJobs2Request setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
        return this;
    }
    public String getSortDirection() {
        return this.sortDirection;
    }

    public DescribeBackupJobs2Request setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public static class DescribeBackupJobs2RequestFilters extends TeaModel {
        /**
         * <p>The key in the query filter. Valid values:</p>
         * <ul>
         * <li><strong>RegionId</strong>: The region ID.</li>
         * <li><strong>PlanId</strong>: The backup plan ID.</li>
         * <li><strong>JobId</strong>: The backup job ID.</li>
         * <li><strong>VaultId</strong>: The vault ID.</li>
         * <li><strong>InstanceId</strong>: The ECS instance ID.</li>
         * <li><strong>Bucket</strong>: The OSS bucket name.</li>
         * <li><strong>FileSystemId</strong>: The file system ID.</li>
         * <li><strong>Status</strong>: The job status.</li>
         * <li><strong>CreatedTime</strong>: The start time of the job.</li>
         * <li><strong>CompleteTime</strong>: The end time of the job.</li>
         * <li><strong>InstanceName</strong>: The Tablestore instance name.</li>
         * <li><strong>BackupType</strong>: The backup job type. This parameter is required only when SourceType is set to COMMON_NAS.</li>
         * <li><strong>ParentId</strong>: The ID of the parent job. This parameter is required when you query subtasks. For example, when SourceType is set to UDM_ECS_DISK, you must specify the ID of a UDM_ECS job.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VaultId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The matching mode. Default value: IN. This parameter specifies the matching operator for the key and value in the filter. Valid values:</p>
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
         * <p>The values of the query filter.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static DescribeBackupJobs2RequestFilters build(java.util.Map<String, ?> map) throws Exception {
            DescribeBackupJobs2RequestFilters self = new DescribeBackupJobs2RequestFilters();
            return TeaModel.build(map, self);
        }

        public DescribeBackupJobs2RequestFilters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeBackupJobs2RequestFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public DescribeBackupJobs2RequestFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
