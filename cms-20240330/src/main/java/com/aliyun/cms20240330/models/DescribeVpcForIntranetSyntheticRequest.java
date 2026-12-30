// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeVpcForIntranetSyntheticRequest extends TeaModel {
    /**
     * <p>The maximum number of data records to return in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The optional string query parameter for pagination. The example value demonstrates the string format only and cannot be used directly for pagination. To query VPCs by page, omit this parameter and use pageNumber and pageSize to specify the page number and page size.</p>
     * 
     * <strong>example:</strong>
     * <p>VGhpcy1pcy1hLXNhbXBsZQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The page number to query. This parameter takes effect only when queryAll is set to false. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of VPCs to return per page. This parameter takes effect only when queryAll is set to false. Valid values: 1 to 50. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to merge the query results of all pages. Valid values:</p>
     * <ul>
     * <li>true: Merges the results of all pages.</li>
     * <li>false: Queries results by page.
     * Default value: false.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("queryAll")
    public Boolean queryAll;

    /**
     * <p>The ID of the region where the VPCs to query are located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The ID of the virtual private cloud (VPC) to query. This parameter is used to filter results by VPC.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1k7m3n9p2q4r6s8t0uv</p>
     */
    @NameInMap("vpcId")
    public String vpcId;

    public static DescribeVpcForIntranetSyntheticRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVpcForIntranetSyntheticRequest self = new DescribeVpcForIntranetSyntheticRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVpcForIntranetSyntheticRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeVpcForIntranetSyntheticRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeVpcForIntranetSyntheticRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeVpcForIntranetSyntheticRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeVpcForIntranetSyntheticRequest setQueryAll(Boolean queryAll) {
        this.queryAll = queryAll;
        return this;
    }
    public Boolean getQueryAll() {
        return this.queryAll;
    }

    public DescribeVpcForIntranetSyntheticRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeVpcForIntranetSyntheticRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
