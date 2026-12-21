// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageListRequest extends TeaModel {
    /**
     * <p>The page number of the page to return. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The number of entries to return on each page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The name of the image repository. Exact match filtering is applied. If you do not specify this parameter, no filter is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>opa-test</p>
     */
    @NameInMap("RepoName")
    public String repoName;

    /**
     * <p>The risk status of the image for exact match filtering. Valid values:</p>
     * <ul>
     * <li><strong>YES</strong>: The image has risks.</li>
     * <li><strong>NO</strong>: The image has no risks.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>YES</p>
     */
    @NameInMap("RiskStatus")
    public String riskStatus;

    public static DescribeImageListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageListRequest self = new DescribeImageListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeImageListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeImageListRequest setRepoName(String repoName) {
        this.repoName = repoName;
        return this;
    }
    public String getRepoName() {
        return this.repoName;
    }

    public DescribeImageListRequest setRiskStatus(String riskStatus) {
        this.riskStatus = riskStatus;
        return this;
    }
    public String getRiskStatus() {
        return this.riskStatus;
    }

}
