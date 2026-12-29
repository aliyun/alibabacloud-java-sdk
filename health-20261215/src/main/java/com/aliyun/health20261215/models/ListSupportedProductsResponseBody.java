// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListSupportedProductsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>产品数据集</p>
     */
    @NameInMap("Data")
    public java.util.List<ListSupportedProductsResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListSupportedProductsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSupportedProductsResponseBody self = new ListSupportedProductsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSupportedProductsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListSupportedProductsResponseBody setData(java.util.List<ListSupportedProductsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListSupportedProductsResponseBodyData> getData() {
        return this.data;
    }

    public ListSupportedProductsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSupportedProductsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSupportedProductsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListSupportedProductsResponseBodyDataProductName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListSupportedProductsResponseBodyDataProductName build(java.util.Map<String, ?> map) throws Exception {
            ListSupportedProductsResponseBodyDataProductName self = new ListSupportedProductsResponseBodyDataProductName();
            return TeaModel.build(map, self);
        }

        public ListSupportedProductsResponseBodyDataProductName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListSupportedProductsResponseBodyDataProductName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListSupportedProductsResponseBodyData extends TeaModel {
        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("ProductName")
        public ListSupportedProductsResponseBodyDataProductName productName;

        public static ListSupportedProductsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSupportedProductsResponseBodyData self = new ListSupportedProductsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSupportedProductsResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListSupportedProductsResponseBodyData setProductName(ListSupportedProductsResponseBodyDataProductName productName) {
            this.productName = productName;
            return this;
        }
        public ListSupportedProductsResponseBodyDataProductName getProductName() {
            return this.productName;
        }

    }

}
