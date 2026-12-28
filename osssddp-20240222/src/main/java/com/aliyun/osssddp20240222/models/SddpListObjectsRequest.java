// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListObjectsRequest extends TeaModel {
    /**
     * <p>The name of the OSS bucket.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The ID of the OSS region where the bucket resides. Specify this region when you call this operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The file category code. You can call the SddpListFileCategories operation to obtain the available codes and names, and then use a code to filter objects of a specific category. If this parameter is not specified, objects of all file categories are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("FileCategoryCode")
    public Long fileCategoryCode;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>Filters results by performing a contains match on the object name. The value can be up to 4,096 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>reports/</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The sorting format consists of a field name, a space, and a direction. asc indicates ascending order, and desc indicates descending order. Sort by Size to view larger objects, by SensitiveCount to view objects that contain more sensitive data, and by RuleCount to view objects with more rule hits. If multiple objects hit the same value, they are sorted in ascending order by object name.</p>
     * 
     * <strong>example:</strong>
     * <p>Size desc</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The maximum number of entries to return per page. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Filters results by the risk level ID of the object. ID 1 corresponds to S0, and IDs 2 to 11 correspond to S1 to S10 in sequence. Separate multiple IDs with commas (,). For example, you can set this parameter to 3,4 to query objects at the S2 or S3 risk level. If this parameter is not specified, no risk level filter is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>2,3</p>
     */
    @NameInMap("RiskLevels")
    public String riskLevels;

    /**
     * <p>Filters results by the IDs of the matched recognition rules. Separate multiple numeric IDs with commas (,). Objects that match any of the specified rules are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>2601,2602</p>
     */
    @NameInMap("RuleIds")
    public String ruleIds;

    public static SddpListObjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpListObjectsRequest self = new SddpListObjectsRequest();
        return TeaModel.build(map, self);
    }

    public SddpListObjectsRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpListObjectsRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpListObjectsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListObjectsRequest setFileCategoryCode(Long fileCategoryCode) {
        this.fileCategoryCode = fileCategoryCode;
        return this;
    }
    public Long getFileCategoryCode() {
        return this.fileCategoryCode;
    }

    public SddpListObjectsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpListObjectsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SddpListObjectsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public SddpListObjectsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public SddpListObjectsRequest setRiskLevels(String riskLevels) {
        this.riskLevels = riskLevels;
        return this;
    }
    public String getRiskLevels() {
        return this.riskLevels;
    }

    public SddpListObjectsRequest setRuleIds(String ruleIds) {
        this.ruleIds = ruleIds;
        return this;
    }
    public String getRuleIds() {
        return this.ruleIds;
    }

}
