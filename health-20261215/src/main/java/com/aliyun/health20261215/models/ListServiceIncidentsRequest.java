// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListServiceIncidentsRequest extends TeaModel {
    /**
     * <p>页码，从1开始</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>每页条数</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>产品code过滤，JSON数组字符串，如[&quot;mysql&quot;,&quot;rds&quot;]</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>地域code过滤，JSON数组字符串，如[&quot;cn-hangzhou&quot;]</p>
     */
    @NameInMap("RegionCode")
    public String regionCode;

    /**
     * <p>开始时间过滤，毫秒时间戳的JSON数组字符串，如[1757064536000]</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static ListServiceIncidentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListServiceIncidentsRequest self = new ListServiceIncidentsRequest();
        return TeaModel.build(map, self);
    }

    public ListServiceIncidentsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListServiceIncidentsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListServiceIncidentsRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public ListServiceIncidentsRequest setRegionCode(String regionCode) {
        this.regionCode = regionCode;
        return this;
    }
    public String getRegionCode() {
        return this.regionCode;
    }

    public ListServiceIncidentsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
