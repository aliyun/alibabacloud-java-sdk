// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheTasksRequest extends TeaModel {
    /**
     * <p>The sort order. Valid values: ASC for ascending order and DESC for descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>Filters tasks by the domain name to refresh.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>Filters tasks by the ID of the cache refresh instance.</p>
     * 
     * <strong>example:</strong>
     * <p>instance-123</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Filters tasks by Internet service provider (ISP). Valid values: TELECOM (China Telecom).</p>
     * 
     * <strong>example:</strong>
     * <p>TELECOM</p>
     */
    @NameInMap("Isp")
    public String isp;

    /**
     * <p>The language of the returned information. Valid values: zh for Chinese and en for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The field by which to sort the task list. Valid values: CREATE_DATE.</p>
     * 
     * <strong>example:</strong>
     * <p>CREATE_DATE</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The page number. Pages start from 1.</p>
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

    public static DescribeIspFlushCacheTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheTasksRequest self = new DescribeIspFlushCacheTasksRequest();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheTasksRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribeIspFlushCacheTasksRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeIspFlushCacheTasksRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeIspFlushCacheTasksRequest setIsp(String isp) {
        this.isp = isp;
        return this;
    }
    public String getIsp() {
        return this.isp;
    }

    public DescribeIspFlushCacheTasksRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeIspFlushCacheTasksRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public DescribeIspFlushCacheTasksRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIspFlushCacheTasksRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
