// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926.models;

import com.aliyun.tea.*;

public class ExportScanResultShrinkRequest extends TeaModel {
    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end time of the query. Specify the time in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-03-11 10:00:00</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The export mode.</p>
     * 
     * <strong>example:</strong>
     * <p>async</p>
     */
    @NameInMap("ExportMode")
    public String exportMode;

    /**
     * <p>The export name.</p>
     * 
     * <strong>example:</strong>
     * <p>Model Protection-2026-12-09 00:00:00 to 2026-12-15 23:59:59</p>
     */
    @NameInMap("ExportName")
    public String exportName;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The query content.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RequestId&quot;:&quot;D83A46FF-9EA6-1477-A0C3-C8FD57C6F572&quot;}</p>
     */
    @NameInMap("Query")
    public String queryShrink;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The export scenario.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN_RESULT_EXPORT_MODEL_PROTECTION</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The sort field.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RequestTime&quot;:&quot;desc&quot;}</p>
     */
    @NameInMap("Sort")
    public String sortShrink;

    /**
     * <p>The start time of the query. Specify the time in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-03-10 10:00:00</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    public static ExportScanResultShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExportScanResultShrinkRequest self = new ExportScanResultShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ExportScanResultShrinkRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ExportScanResultShrinkRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public ExportScanResultShrinkRequest setExportMode(String exportMode) {
        this.exportMode = exportMode;
        return this;
    }
    public String getExportMode() {
        return this.exportMode;
    }

    public ExportScanResultShrinkRequest setExportName(String exportName) {
        this.exportName = exportName;
        return this;
    }
    public String getExportName() {
        return this.exportName;
    }

    public ExportScanResultShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ExportScanResultShrinkRequest setQueryShrink(String queryShrink) {
        this.queryShrink = queryShrink;
        return this;
    }
    public String getQueryShrink() {
        return this.queryShrink;
    }

    public ExportScanResultShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ExportScanResultShrinkRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public ExportScanResultShrinkRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public ExportScanResultShrinkRequest setSortShrink(String sortShrink) {
        this.sortShrink = sortShrink;
        return this;
    }
    public String getSortShrink() {
        return this.sortShrink;
    }

    public ExportScanResultShrinkRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

}
