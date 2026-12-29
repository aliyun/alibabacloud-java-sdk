// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>分页的服务事件列表</p>
     */
    @NameInMap("Data")
    public ListIncidentsResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListIncidentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentsResponseBody self = new ListIncidentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListIncidentsResponseBody setData(ListIncidentsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListIncidentsResponseBodyData getData() {
        return this.data;
    }

    public ListIncidentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIncidentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIncidentsResponseBodyDataApiPagination extends TeaModel {
        @NameInMap("Limit")
        public Integer limit;

        @NameInMap("Page")
        public Integer page;

        public static ListIncidentsResponseBodyDataApiPagination build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataApiPagination self = new ListIncidentsResponseBodyDataApiPagination();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataApiPagination setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }
        public Integer getLimit() {
            return this.limit;
        }

        public ListIncidentsResponseBodyDataApiPagination setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

    }

    public static class ListIncidentsResponseBodyDataDataImpactProductsProductName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentsResponseBodyDataDataImpactProductsProductName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataDataImpactProductsProductName self = new ListIncidentsResponseBodyDataDataImpactProductsProductName();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataDataImpactProductsProductName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentsResponseBodyDataDataImpactProductsProductName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentsResponseBodyDataDataImpactProducts extends TeaModel {
        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("ProductName")
        public ListIncidentsResponseBodyDataDataImpactProductsProductName productName;

        public static ListIncidentsResponseBodyDataDataImpactProducts build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataDataImpactProducts self = new ListIncidentsResponseBodyDataDataImpactProducts();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataDataImpactProducts setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListIncidentsResponseBodyDataDataImpactProducts setProductName(ListIncidentsResponseBodyDataDataImpactProductsProductName productName) {
            this.productName = productName;
            return this;
        }
        public ListIncidentsResponseBodyDataDataImpactProductsProductName getProductName() {
            return this.productName;
        }

    }

    public static class ListIncidentsResponseBodyDataDataImpactRegionsRegionName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentsResponseBodyDataDataImpactRegionsRegionName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataDataImpactRegionsRegionName self = new ListIncidentsResponseBodyDataDataImpactRegionsRegionName();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataDataImpactRegionsRegionName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentsResponseBodyDataDataImpactRegionsRegionName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentsResponseBodyDataDataImpactRegions extends TeaModel {
        @NameInMap("RegionCode")
        public String regionCode;

        @NameInMap("RegionName")
        public ListIncidentsResponseBodyDataDataImpactRegionsRegionName regionName;

        public static ListIncidentsResponseBodyDataDataImpactRegions build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataDataImpactRegions self = new ListIncidentsResponseBodyDataDataImpactRegions();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataDataImpactRegions setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListIncidentsResponseBodyDataDataImpactRegions setRegionName(ListIncidentsResponseBodyDataDataImpactRegionsRegionName regionName) {
            this.regionName = regionName;
            return this;
        }
        public ListIncidentsResponseBodyDataDataImpactRegionsRegionName getRegionName() {
            return this.regionName;
        }

    }

    public static class ListIncidentsResponseBodyDataDataTitle extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentsResponseBodyDataDataTitle build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataDataTitle self = new ListIncidentsResponseBodyDataDataTitle();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataDataTitle setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentsResponseBodyDataDataTitle setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentsResponseBodyDataData extends TeaModel {
        @NameInMap("GmtCreateTimeStamp")
        public Long gmtCreateTimeStamp;

        @NameInMap("ImpactProducts")
        public java.util.List<ListIncidentsResponseBodyDataDataImpactProducts> impactProducts;

        @NameInMap("ImpactRegions")
        public java.util.List<ListIncidentsResponseBodyDataDataImpactRegions> impactRegions;

        @NameInMap("LastUpdateTimeStamp")
        public Long lastUpdateTimeStamp;

        /**
         * <p>事件类型，service_failure为服务异常</p>
         */
        @NameInMap("PhdType")
        public String phdType;

        @NameInMap("StartTimeStamp")
        public Long startTimeStamp;

        /**
         * <p>状态，1处理中，2已完成</p>
         */
        @NameInMap("Status")
        public Integer status;

        @NameInMap("Title")
        public ListIncidentsResponseBodyDataDataTitle title;

        /**
         * <p>事件单号</p>
         */
        @NameInMap("Vid")
        public String vid;

        public static ListIncidentsResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyDataData self = new ListIncidentsResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyDataData setGmtCreateTimeStamp(Long gmtCreateTimeStamp) {
            this.gmtCreateTimeStamp = gmtCreateTimeStamp;
            return this;
        }
        public Long getGmtCreateTimeStamp() {
            return this.gmtCreateTimeStamp;
        }

        public ListIncidentsResponseBodyDataData setImpactProducts(java.util.List<ListIncidentsResponseBodyDataDataImpactProducts> impactProducts) {
            this.impactProducts = impactProducts;
            return this;
        }
        public java.util.List<ListIncidentsResponseBodyDataDataImpactProducts> getImpactProducts() {
            return this.impactProducts;
        }

        public ListIncidentsResponseBodyDataData setImpactRegions(java.util.List<ListIncidentsResponseBodyDataDataImpactRegions> impactRegions) {
            this.impactRegions = impactRegions;
            return this;
        }
        public java.util.List<ListIncidentsResponseBodyDataDataImpactRegions> getImpactRegions() {
            return this.impactRegions;
        }

        public ListIncidentsResponseBodyDataData setLastUpdateTimeStamp(Long lastUpdateTimeStamp) {
            this.lastUpdateTimeStamp = lastUpdateTimeStamp;
            return this;
        }
        public Long getLastUpdateTimeStamp() {
            return this.lastUpdateTimeStamp;
        }

        public ListIncidentsResponseBodyDataData setPhdType(String phdType) {
            this.phdType = phdType;
            return this;
        }
        public String getPhdType() {
            return this.phdType;
        }

        public ListIncidentsResponseBodyDataData setStartTimeStamp(Long startTimeStamp) {
            this.startTimeStamp = startTimeStamp;
            return this;
        }
        public Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        public ListIncidentsResponseBodyDataData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListIncidentsResponseBodyDataData setTitle(ListIncidentsResponseBodyDataDataTitle title) {
            this.title = title;
            return this;
        }
        public ListIncidentsResponseBodyDataDataTitle getTitle() {
            return this.title;
        }

        public ListIncidentsResponseBodyDataData setVid(String vid) {
            this.vid = vid;
            return this;
        }
        public String getVid() {
            return this.vid;
        }

    }

    public static class ListIncidentsResponseBodyData extends TeaModel {
        @NameInMap("ApiPagination")
        public ListIncidentsResponseBodyDataApiPagination apiPagination;

        @NameInMap("Data")
        public java.util.List<ListIncidentsResponseBodyDataData> data;

        @NameInMap("Total")
        public Long total;

        public static ListIncidentsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentsResponseBodyData self = new ListIncidentsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIncidentsResponseBodyData setApiPagination(ListIncidentsResponseBodyDataApiPagination apiPagination) {
            this.apiPagination = apiPagination;
            return this;
        }
        public ListIncidentsResponseBodyDataApiPagination getApiPagination() {
            return this.apiPagination;
        }

        public ListIncidentsResponseBodyData setData(java.util.List<ListIncidentsResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListIncidentsResponseBodyDataData> getData() {
            return this.data;
        }

        public ListIncidentsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
