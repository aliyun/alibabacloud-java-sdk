// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactProductsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>影响产品列表</p>
     */
    @NameInMap("Data")
    public java.util.List<ListIncidentImpactProductsResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListIncidentImpactProductsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactProductsResponseBody self = new ListIncidentImpactProductsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactProductsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListIncidentImpactProductsResponseBody setData(java.util.List<ListIncidentImpactProductsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListIncidentImpactProductsResponseBodyData> getData() {
        return this.data;
    }

    public ListIncidentImpactProductsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIncidentImpactProductsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentImpactProductsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIncidentImpactProductsResponseBodyDataProductName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentImpactProductsResponseBodyDataProductName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactProductsResponseBodyDataProductName self = new ListIncidentImpactProductsResponseBodyDataProductName();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactProductsResponseBodyDataProductName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentImpactProductsResponseBodyDataProductName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentImpactProductsResponseBodyData extends TeaModel {
        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("ProductName")
        public ListIncidentImpactProductsResponseBodyDataProductName productName;

        public static ListIncidentImpactProductsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactProductsResponseBodyData self = new ListIncidentImpactProductsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactProductsResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListIncidentImpactProductsResponseBodyData setProductName(ListIncidentImpactProductsResponseBodyDataProductName productName) {
            this.productName = productName;
            return this;
        }
        public ListIncidentImpactProductsResponseBodyDataProductName getProductName() {
            return this.productName;
        }

    }

}
