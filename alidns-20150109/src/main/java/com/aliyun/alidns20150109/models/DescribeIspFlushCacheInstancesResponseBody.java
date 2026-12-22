// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheInstancesResponseBody extends TeaModel {
    /**
     * <p>The ISP cache refresh instances that match the query conditions.</p>
     */
    @NameInMap("IspFlushCacheInstances")
    public java.util.List<DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances> ispFlushCacheInstances;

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
     * <p>The ID of the request.</p>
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

    public static DescribeIspFlushCacheInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheInstancesResponseBody self = new DescribeIspFlushCacheInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheInstancesResponseBody setIspFlushCacheInstances(java.util.List<DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances> ispFlushCacheInstances) {
        this.ispFlushCacheInstances = ispFlushCacheInstances;
        return this;
    }
    public java.util.List<DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances> getIspFlushCacheInstances() {
        return this.ispFlushCacheInstances;
    }

    public DescribeIspFlushCacheInstancesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIspFlushCacheInstancesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeIspFlushCacheInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIspFlushCacheInstancesResponseBody setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
        return this;
    }
    public Integer getTotalItems() {
        return this.totalItems;
    }

    public DescribeIspFlushCacheInstancesResponseBody setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
        return this;
    }
    public Integer getTotalPages() {
        return this.totalPages;
    }

    public static class DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo extends TeaModel {
        /**
         * <p>The total cache refresh quota available to the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceQuota")
        public Integer instanceQuota;

        /**
         * <p>The used cache refresh quota of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceQuotaUsed")
        public Integer instanceQuotaUsed;

        public static DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo self = new DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo setInstanceQuota(Integer instanceQuota) {
            this.instanceQuota = instanceQuota;
            return this;
        }
        public Integer getInstanceQuota() {
            return this.instanceQuota;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo setInstanceQuotaUsed(Integer instanceQuotaUsed) {
            this.instanceQuotaUsed = instanceQuotaUsed;
            return this;
        }
        public Integer getInstanceQuotaUsed() {
            return this.instanceQuotaUsed;
        }

    }

    public static class DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances extends TeaModel {
        /**
         * <p>The time when the instance expires. The time is in UTC and follows the yyyy-MM-ddTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14T00:00Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The UNIX timestamp in milliseconds when the instance expires.</p>
         * 
         * <strong>example:</strong>
         * <p>1718323200000</p>
         */
        @NameInMap("ExpireTimestamp")
        public Long expireTimestamp;

        /**
         * <p>The ID of the cache refresh instance.</p>
         * 
         * <strong>example:</strong>
         * <p>instance-123</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the cache refresh instance.</p>
         * 
         * <strong>example:</strong>
         * <p>updated-name</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The ISP to which the instance belongs. Valid values: TELECOM.</p>
         * 
         * <strong>example:</strong>
         * <p>TELECOM</p>
         */
        @NameInMap("Isp")
        public String isp;

        /**
         * <p>The cache refresh quota information for the instance.</p>
         */
        @NameInMap("QuotaInfo")
        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo quotaInfo;

        /**
         * <p>The instance status. Valid values: NORMAL for normal, EXHAUSTED for quota exhausted, and EXPIRED for expired.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The version code of the plan associated with the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("VersionCode")
        public String versionCode;

        public static DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances self = new DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances();
            return TeaModel.build(map, self);
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setExpireTimestamp(Long expireTimestamp) {
            this.expireTimestamp = expireTimestamp;
            return this;
        }
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setQuotaInfo(DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo quotaInfo) {
            this.quotaInfo = quotaInfo;
            return this;
        }
        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstancesQuotaInfo getQuotaInfo() {
            return this.quotaInfo;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeIspFlushCacheInstancesResponseBodyIspFlushCacheInstances setVersionCode(String versionCode) {
            this.versionCode = versionCode;
            return this;
        }
        public String getVersionCode() {
            return this.versionCode;
        }

    }

}
