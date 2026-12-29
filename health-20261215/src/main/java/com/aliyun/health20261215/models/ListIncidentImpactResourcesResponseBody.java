// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactResourcesResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>分页的影响资源列表</p>
     */
    @NameInMap("Data")
    public ListIncidentImpactResourcesResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListIncidentImpactResourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactResourcesResponseBody self = new ListIncidentImpactResourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactResourcesResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListIncidentImpactResourcesResponseBody setData(ListIncidentImpactResourcesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListIncidentImpactResourcesResponseBodyData getData() {
        return this.data;
    }

    public ListIncidentImpactResourcesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIncidentImpactResourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentImpactResourcesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIncidentImpactResourcesResponseBodyDataApiPagination extends TeaModel {
        @NameInMap("Limit")
        public Integer limit;

        @NameInMap("Page")
        public Integer page;

        public static ListIncidentImpactResourcesResponseBodyDataApiPagination build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataApiPagination self = new ListIncidentImpactResourcesResponseBodyDataApiPagination();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataApiPagination setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }
        public Integer getLimit() {
            return this.limit;
        }

        public ListIncidentImpactResourcesResponseBodyDataApiPagination setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyDataDataProductProductName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentImpactResourcesResponseBodyDataDataProductProductName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataDataProductProductName self = new ListIncidentImpactResourcesResponseBodyDataDataProductProductName();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataDataProductProductName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentImpactResourcesResponseBodyDataDataProductProductName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyDataDataProduct extends TeaModel {
        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("ProductName")
        public ListIncidentImpactResourcesResponseBodyDataDataProductProductName productName;

        public static ListIncidentImpactResourcesResponseBodyDataDataProduct build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataDataProduct self = new ListIncidentImpactResourcesResponseBodyDataDataProduct();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataDataProduct setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListIncidentImpactResourcesResponseBodyDataDataProduct setProductName(ListIncidentImpactResourcesResponseBodyDataDataProductProductName productName) {
            this.productName = productName;
            return this;
        }
        public ListIncidentImpactResourcesResponseBodyDataDataProductProductName getProductName() {
            return this.productName;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName self = new ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyDataDataRegion extends TeaModel {
        @NameInMap("RegionCode")
        public String regionCode;

        @NameInMap("RegionName")
        public ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName regionName;

        public static ListIncidentImpactResourcesResponseBodyDataDataRegion build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataDataRegion self = new ListIncidentImpactResourcesResponseBodyDataDataRegion();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataDataRegion setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListIncidentImpactResourcesResponseBodyDataDataRegion setRegionName(ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName regionName) {
            this.regionName = regionName;
            return this;
        }
        public ListIncidentImpactResourcesResponseBodyDataDataRegionRegionName getRegionName() {
            return this.regionName;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyDataData extends TeaModel {
        @NameInMap("Product")
        public ListIncidentImpactResourcesResponseBodyDataDataProduct product;

        @NameInMap("Region")
        public ListIncidentImpactResourcesResponseBodyDataDataRegion region;

        @NameInMap("ResourceId")
        public String resourceId;

        public static ListIncidentImpactResourcesResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyDataData self = new ListIncidentImpactResourcesResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyDataData setProduct(ListIncidentImpactResourcesResponseBodyDataDataProduct product) {
            this.product = product;
            return this;
        }
        public ListIncidentImpactResourcesResponseBodyDataDataProduct getProduct() {
            return this.product;
        }

        public ListIncidentImpactResourcesResponseBodyDataData setRegion(ListIncidentImpactResourcesResponseBodyDataDataRegion region) {
            this.region = region;
            return this;
        }
        public ListIncidentImpactResourcesResponseBodyDataDataRegion getRegion() {
            return this.region;
        }

        public ListIncidentImpactResourcesResponseBodyDataData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

    public static class ListIncidentImpactResourcesResponseBodyData extends TeaModel {
        @NameInMap("ApiPagination")
        public ListIncidentImpactResourcesResponseBodyDataApiPagination apiPagination;

        @NameInMap("Data")
        public java.util.List<ListIncidentImpactResourcesResponseBodyDataData> data;

        @NameInMap("Total")
        public Long total;

        public static ListIncidentImpactResourcesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactResourcesResponseBodyData self = new ListIncidentImpactResourcesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactResourcesResponseBodyData setApiPagination(ListIncidentImpactResourcesResponseBodyDataApiPagination apiPagination) {
            this.apiPagination = apiPagination;
            return this;
        }
        public ListIncidentImpactResourcesResponseBodyDataApiPagination getApiPagination() {
            return this.apiPagination;
        }

        public ListIncidentImpactResourcesResponseBodyData setData(java.util.List<ListIncidentImpactResourcesResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListIncidentImpactResourcesResponseBodyDataData> getData() {
            return this.data;
        }

        public ListIncidentImpactResourcesResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
