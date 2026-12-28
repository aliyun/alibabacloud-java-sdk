// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListDashboardBucketsResponseBody extends TeaModel {
    /**
     * <p>The current page number returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The recognition statistics for each bucket on the current page.</p>
     */
    @NameInMap("Items")
    public java.util.List<SddpListDashboardBucketsResponseBodyItems> items;

    /**
     * <p>The number of records per page used for the current pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The unique identifier of the request, which can be used to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the asynchronous query. Processing indicates that the query is in progress, and Completed indicates that the results are ready.</p>
     * 
     * <strong>example:</strong>
     * <p>Completed</p>
     */
    @NameInMap("SyncStatus")
    public String syncStatus;

    /**
     * <p>The total number of records that meet the current query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static SddpListDashboardBucketsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListDashboardBucketsResponseBody self = new SddpListDashboardBucketsResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListDashboardBucketsResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListDashboardBucketsResponseBody setItems(java.util.List<SddpListDashboardBucketsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SddpListDashboardBucketsResponseBodyItems> getItems() {
        return this.items;
    }

    public SddpListDashboardBucketsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public SddpListDashboardBucketsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpListDashboardBucketsResponseBody setSyncStatus(String syncStatus) {
        this.syncStatus = syncStatus;
        return this;
    }
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public SddpListDashboardBucketsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class SddpListDashboardBucketsResponseBodyItemsModelTags extends TeaModel {
        /**
         * <p>The model tag ID.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The model tag name. Available only when the name is included in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>Sensitive data</p>
         */
        @NameInMap("Name")
        public String name;

        public static SddpListDashboardBucketsResponseBodyItemsModelTags build(java.util.Map<String, ?> map) throws Exception {
            SddpListDashboardBucketsResponseBodyItemsModelTags self = new SddpListDashboardBucketsResponseBodyItemsModelTags();
            return TeaModel.build(map, self);
        }

        public SddpListDashboardBucketsResponseBodyItemsModelTags setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpListDashboardBucketsResponseBodyItemsModelTags setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class SddpListDashboardBucketsResponseBodyItems extends TeaModel {
        /**
         * <p>The number of objects at each risk level, corresponding to S0 to S10 in sequence, separated by commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>22,0,8,0,0,0,0,0,0,0,0</p>
         */
        @NameInMap("CountDetails")
        public String countDetails;

        /**
         * <p>The bucket identifier, which is the same as the Name.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The latest scan time among the recognized objects in the bucket, in the format of a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("LastFinishTime")
        public Long lastFinishTime;

        /**
         * <p>The list of model tags matched in the latest recognition results of the bucket.</p>
         */
        @NameInMap("ModelTags")
        public java.util.List<SddpListDashboardBucketsResponseBodyItemsModelTags> modelTags;

        /**
         * <p>The bucket name.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The asset type code. OSS is returned for OSS buckets.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The ID of the OSS region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The name of the OSS region.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou)</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        /**
         * <p>The highest risk level of the recognized objects in the bucket. The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The number of objects in the bucket that match at least one piece of sensitive data.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("SensitiveCount")
        public Long sensitiveCount;

        /**
         * <p>The ID of the recognition template used by OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>99</p>
         */
        @NameInMap("TemplateId")
        public Long templateId;

        /**
         * <p>The number of objects included in the recognition result statistics for the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static SddpListDashboardBucketsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SddpListDashboardBucketsResponseBodyItems self = new SddpListDashboardBucketsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SddpListDashboardBucketsResponseBodyItems setCountDetails(String countDetails) {
            this.countDetails = countDetails;
            return this;
        }
        public String getCountDetails() {
            return this.countDetails;
        }

        public SddpListDashboardBucketsResponseBodyItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public SddpListDashboardBucketsResponseBodyItems setLastFinishTime(Long lastFinishTime) {
            this.lastFinishTime = lastFinishTime;
            return this;
        }
        public Long getLastFinishTime() {
            return this.lastFinishTime;
        }

        public SddpListDashboardBucketsResponseBodyItems setModelTags(java.util.List<SddpListDashboardBucketsResponseBodyItemsModelTags> modelTags) {
            this.modelTags = modelTags;
            return this;
        }
        public java.util.List<SddpListDashboardBucketsResponseBodyItemsModelTags> getModelTags() {
            return this.modelTags;
        }

        public SddpListDashboardBucketsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SddpListDashboardBucketsResponseBodyItems setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public SddpListDashboardBucketsResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpListDashboardBucketsResponseBodyItems setRegionName(String regionName) {
            this.regionName = regionName;
            return this;
        }
        public String getRegionName() {
            return this.regionName;
        }

        public SddpListDashboardBucketsResponseBodyItems setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public SddpListDashboardBucketsResponseBodyItems setSensitiveCount(Long sensitiveCount) {
            this.sensitiveCount = sensitiveCount;
            return this;
        }
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        public SddpListDashboardBucketsResponseBodyItems setTemplateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }
        public Long getTemplateId() {
            return this.templateId;
        }

        public SddpListDashboardBucketsResponseBodyItems setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
