// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheInstancesRequest extends TeaModel {
    /**
     * <p>The sort order. Valid values: ASC for ascending order and DESC for descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The Internet service provider (ISP) to filter by. Valid values: TELECOM.</p>
     * 
     * <strong>example:</strong>
     * <p>TELECOM</p>
     */
    @NameInMap("Isp")
    public String isp;

    /**
     * <p>The keyword used to query by instance ID or name.</p>
     * 
     * <strong>example:</strong>
     * <p>instance-123</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The language of the returned information. Valid values: zh for Chinese and en for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The field used to sort the instance list. Valid values: EXPIRE_DATE.</p>
     * 
     * <strong>example:</strong>
     * <p>EXPIRE_DATE</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The number of the page to return. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The keyword type. Valid values: INSTANCE_ID for instance ID and INSTANCE_NAME for instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>INSTANCE_ID</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeIspFlushCacheInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheInstancesRequest self = new DescribeIspFlushCacheInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheInstancesRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribeIspFlushCacheInstancesRequest setIsp(String isp) {
        this.isp = isp;
        return this;
    }
    public String getIsp() {
        return this.isp;
    }

    public DescribeIspFlushCacheInstancesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribeIspFlushCacheInstancesRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeIspFlushCacheInstancesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public DescribeIspFlushCacheInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIspFlushCacheInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeIspFlushCacheInstancesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
