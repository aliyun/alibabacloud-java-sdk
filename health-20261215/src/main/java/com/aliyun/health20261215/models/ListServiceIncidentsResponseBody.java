// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListServiceIncidentsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>分页的服务异常事件列表</p>
     */
    @NameInMap("Data")
    public ListServiceIncidentsResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListServiceIncidentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListServiceIncidentsResponseBody self = new ListServiceIncidentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListServiceIncidentsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListServiceIncidentsResponseBody setData(ListServiceIncidentsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListServiceIncidentsResponseBodyData getData() {
        return this.data;
    }

    public ListServiceIncidentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListServiceIncidentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListServiceIncidentsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListServiceIncidentsResponseBodyDataApiPagination extends TeaModel {
        @NameInMap("Limit")
        public Integer limit;

        @NameInMap("Page")
        public Integer page;

        public static ListServiceIncidentsResponseBodyDataApiPagination build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataApiPagination self = new ListServiceIncidentsResponseBodyDataApiPagination();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataApiPagination setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }
        public Integer getLimit() {
            return this.limit;
        }

        public ListServiceIncidentsResponseBodyDataApiPagination setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataDataImpactProductsProductName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListServiceIncidentsResponseBodyDataDataImpactProductsProductName build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataDataImpactProductsProductName self = new ListServiceIncidentsResponseBodyDataDataImpactProductsProductName();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataDataImpactProductsProductName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListServiceIncidentsResponseBodyDataDataImpactProductsProductName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataDataImpactProducts extends TeaModel {
        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("ProductName")
        public ListServiceIncidentsResponseBodyDataDataImpactProductsProductName productName;

        public static ListServiceIncidentsResponseBodyDataDataImpactProducts build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataDataImpactProducts self = new ListServiceIncidentsResponseBodyDataDataImpactProducts();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataDataImpactProducts setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListServiceIncidentsResponseBodyDataDataImpactProducts setProductName(ListServiceIncidentsResponseBodyDataDataImpactProductsProductName productName) {
            this.productName = productName;
            return this;
        }
        public ListServiceIncidentsResponseBodyDataDataImpactProductsProductName getProductName() {
            return this.productName;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName self = new ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataDataImpactRegions extends TeaModel {
        @NameInMap("RegionCode")
        public String regionCode;

        @NameInMap("RegionName")
        public ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName regionName;

        public static ListServiceIncidentsResponseBodyDataDataImpactRegions build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataDataImpactRegions self = new ListServiceIncidentsResponseBodyDataDataImpactRegions();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataDataImpactRegions setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListServiceIncidentsResponseBodyDataDataImpactRegions setRegionName(ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName regionName) {
            this.regionName = regionName;
            return this;
        }
        public ListServiceIncidentsResponseBodyDataDataImpactRegionsRegionName getRegionName() {
            return this.regionName;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataDataTitle extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListServiceIncidentsResponseBodyDataDataTitle build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataDataTitle self = new ListServiceIncidentsResponseBodyDataDataTitle();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataDataTitle setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListServiceIncidentsResponseBodyDataDataTitle setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListServiceIncidentsResponseBodyDataData extends TeaModel {
        @NameInMap("GmtCreateTimeStamp")
        public Long gmtCreateTimeStamp;

        @NameInMap("ImpactProducts")
        public java.util.List<ListServiceIncidentsResponseBodyDataDataImpactProducts> impactProducts;

        @NameInMap("ImpactRegions")
        public java.util.List<ListServiceIncidentsResponseBodyDataDataImpactRegions> impactRegions;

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
        public ListServiceIncidentsResponseBodyDataDataTitle title;

        /**
         * <p>事件单号</p>
         */
        @NameInMap("Vid")
        public String vid;

        public static ListServiceIncidentsResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyDataData self = new ListServiceIncidentsResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyDataData setGmtCreateTimeStamp(Long gmtCreateTimeStamp) {
            this.gmtCreateTimeStamp = gmtCreateTimeStamp;
            return this;
        }
        public Long getGmtCreateTimeStamp() {
            return this.gmtCreateTimeStamp;
        }

        public ListServiceIncidentsResponseBodyDataData setImpactProducts(java.util.List<ListServiceIncidentsResponseBodyDataDataImpactProducts> impactProducts) {
            this.impactProducts = impactProducts;
            return this;
        }
        public java.util.List<ListServiceIncidentsResponseBodyDataDataImpactProducts> getImpactProducts() {
            return this.impactProducts;
        }

        public ListServiceIncidentsResponseBodyDataData setImpactRegions(java.util.List<ListServiceIncidentsResponseBodyDataDataImpactRegions> impactRegions) {
            this.impactRegions = impactRegions;
            return this;
        }
        public java.util.List<ListServiceIncidentsResponseBodyDataDataImpactRegions> getImpactRegions() {
            return this.impactRegions;
        }

        public ListServiceIncidentsResponseBodyDataData setLastUpdateTimeStamp(Long lastUpdateTimeStamp) {
            this.lastUpdateTimeStamp = lastUpdateTimeStamp;
            return this;
        }
        public Long getLastUpdateTimeStamp() {
            return this.lastUpdateTimeStamp;
        }

        public ListServiceIncidentsResponseBodyDataData setPhdType(String phdType) {
            this.phdType = phdType;
            return this;
        }
        public String getPhdType() {
            return this.phdType;
        }

        public ListServiceIncidentsResponseBodyDataData setStartTimeStamp(Long startTimeStamp) {
            this.startTimeStamp = startTimeStamp;
            return this;
        }
        public Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        public ListServiceIncidentsResponseBodyDataData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListServiceIncidentsResponseBodyDataData setTitle(ListServiceIncidentsResponseBodyDataDataTitle title) {
            this.title = title;
            return this;
        }
        public ListServiceIncidentsResponseBodyDataDataTitle getTitle() {
            return this.title;
        }

        public ListServiceIncidentsResponseBodyDataData setVid(String vid) {
            this.vid = vid;
            return this;
        }
        public String getVid() {
            return this.vid;
        }

    }

    public static class ListServiceIncidentsResponseBodyData extends TeaModel {
        @NameInMap("ApiPagination")
        public ListServiceIncidentsResponseBodyDataApiPagination apiPagination;

        @NameInMap("Data")
        public java.util.List<ListServiceIncidentsResponseBodyDataData> data;

        @NameInMap("Total")
        public Long total;

        public static ListServiceIncidentsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListServiceIncidentsResponseBodyData self = new ListServiceIncidentsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListServiceIncidentsResponseBodyData setApiPagination(ListServiceIncidentsResponseBodyDataApiPagination apiPagination) {
            this.apiPagination = apiPagination;
            return this;
        }
        public ListServiceIncidentsResponseBodyDataApiPagination getApiPagination() {
            return this.apiPagination;
        }

        public ListServiceIncidentsResponseBodyData setData(java.util.List<ListServiceIncidentsResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListServiceIncidentsResponseBodyDataData> getData() {
            return this.data;
        }

        public ListServiceIncidentsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
