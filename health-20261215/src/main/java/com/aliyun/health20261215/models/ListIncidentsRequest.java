// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentsRequest extends TeaModel {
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

    /**
     * <p>状态过滤，JSON数组字符串，1处理中，2已完成，如[1,2]</p>
     */
    @NameInMap("Status")
    public String status;

    public static ListIncidentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentsRequest self = new ListIncidentsRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListIncidentsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListIncidentsRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public ListIncidentsRequest setRegionCode(String regionCode) {
        this.regionCode = regionCode;
        return this;
    }
    public String getRegionCode() {
        return this.regionCode;
    }

    public ListIncidentsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListIncidentsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
