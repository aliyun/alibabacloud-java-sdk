// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageInstancesRequest extends TeaModel {
    /**
     * <p>Sets the conditions for searching assets. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>name</strong>: The search field.</li>
     * <li><strong>value</strong>: The value of the search field.</li>
     * <li><strong>logicalExp</strong>: The logical relationship between multiple values of the search field. Valid values:<ul>
     * <li><strong>OR</strong>: The logical relationship between multiple values is OR.</li>
     * <li><strong>AND</strong>: The logical relationship between multiple values is AND.<blockquote>
     * <p>You can call the <a href="~~DescribeImageCriteria~~">DescribeImageCriteria</a> operation to query the supported search conditions.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;instanceId&quot;,&quot;value&quot;:&quot;390100182&quot;,&quot;logicalExp&quot;:&quot;AND&quot;}]</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The page number of the page to return. Pages start from page <strong>1</strong>. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Sets the logical relationship between multiple search conditions. Valid values:</p>
     * <ul>
     * <li><strong>OR</strong>: The logical relationship between multiple search conditions is OR.</li>
     * <li><strong>AND</strong>: The logical relationship between multiple search conditions is AND.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OR</p>
     */
    @NameInMap("LogicalExp")
    public String logicalExp;

    /**
     * <p>The maximum number of entries to return on each page in a paging query. Default value: 20. If this parameter is left empty, 20 entries are returned by default. Do not leave this parameter empty.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether the image has been scanned. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Scanned.</li>
     * <li><strong>false</strong>: Not scanned.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Scanned")
    public Boolean scanned;

    /**
     * <p>The sort field. Valid values: ALARM_COUNT, VUL_COUNT, HC_COUNT, and LAST_SUCCESSFUL_SCAN_TIME. If this parameter is not specified, the images are sorted in descending order of update time.</p>
     * 
     * <strong>example:</strong>
     * <p>LAST_SUCCESSFUL_SCAN_TIME</p>
     */
    @NameInMap("SortField")
    public String sortField;

    /**
     * <p>The sort order. Valid values: ASC and DESC. This parameter must be specified together with SortField. If SortField is specified and this parameter is not, the default value is DESC.</p>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    public static DescribeImageInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageInstancesRequest self = new DescribeImageInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageInstancesRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public DescribeImageInstancesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeImageInstancesRequest setLogicalExp(String logicalExp) {
        this.logicalExp = logicalExp;
        return this;
    }
    public String getLogicalExp() {
        return this.logicalExp;
    }

    public DescribeImageInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeImageInstancesRequest setScanned(Boolean scanned) {
        this.scanned = scanned;
        return this;
    }
    public Boolean getScanned() {
        return this.scanned;
    }

    public DescribeImageInstancesRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public DescribeImageInstancesRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

}
