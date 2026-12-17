// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeResolverEndpointsRequest extends TeaModel {
    /**
     * <p>The keyword of the endpoint name. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Endpoint-test</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li><p>zh: Chinese.</p>
     * </li>
     * <li><p>en: English.</p>
     * </li>
     * </ul>
     * <p>Default value: en.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The paging settings for the page number in a paged query. The starting value is 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The paging settings for the data volume per page in a paged query. Maximum value: 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The status of the endpoint. Valid values:</p>
     * <ul>
     * <li>SUCCESS: Normal.</li>
     * <li>INIT: Creating.</li>
     * <li>FAILED: Creation failed.</li>
     * <li>CHANGE_INIT: Updating.</li>
     * <li>CHANGE_FAILED: Update failed.</li>
     * <li>EXCEPTION: Abnormal.</li>
     * </ul>
     * <blockquote>
     * <p>If this parameter is not specified, all endpoints are queried. If this parameter is specified, only endpoints in the specified status are queried.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The region ID of the outbound VPC.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-zhangjiakou</p>
     */
    @NameInMap("VpcRegionId")
    public String vpcRegionId;

    public static DescribeResolverEndpointsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeResolverEndpointsRequest self = new DescribeResolverEndpointsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeResolverEndpointsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribeResolverEndpointsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeResolverEndpointsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeResolverEndpointsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeResolverEndpointsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeResolverEndpointsRequest setVpcRegionId(String vpcRegionId) {
        this.vpcRegionId = vpcRegionId;
        return this;
    }
    public String getVpcRegionId() {
        return this.vpcRegionId;
    }

}
