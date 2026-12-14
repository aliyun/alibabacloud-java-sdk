// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20210510.models;

import com.aliyun.tea.*;

public class ListProductsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    @NameInMap("Data")
    public java.util.List<ListProductsResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListProductsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListProductsResponseBody self = new ListProductsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListProductsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListProductsResponseBody setData(java.util.List<ListProductsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListProductsResponseBodyData> getData() {
        return this.data;
    }

    public ListProductsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListProductsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListProductsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListProductsResponseBodyDataRoots extends TeaModel {
        @NameInMap("CategoryId")
        public Long categoryId;

        @NameInMap("CategoryName")
        public String categoryName;

        public static ListProductsResponseBodyDataRoots build(java.util.Map<String, ?> map) throws Exception {
            ListProductsResponseBodyDataRoots self = new ListProductsResponseBodyDataRoots();
            return TeaModel.build(map, self);
        }

        public ListProductsResponseBodyDataRoots setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }
        public Long getCategoryId() {
            return this.categoryId;
        }

        public ListProductsResponseBodyDataRoots setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

    }

    public static class ListProductsResponseBodyData extends TeaModel {
        @NameInMap("OrderNumber")
        public Integer orderNumber;

        @NameInMap("Roots")
        public java.util.List<ListProductsResponseBodyDataRoots> roots;

        @NameInMap("TopCategoryId")
        public Long topCategoryId;

        @NameInMap("TopCategoryName")
        public String topCategoryName;

        public static ListProductsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListProductsResponseBodyData self = new ListProductsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListProductsResponseBodyData setOrderNumber(Integer orderNumber) {
            this.orderNumber = orderNumber;
            return this;
        }
        public Integer getOrderNumber() {
            return this.orderNumber;
        }

        public ListProductsResponseBodyData setRoots(java.util.List<ListProductsResponseBodyDataRoots> roots) {
            this.roots = roots;
            return this;
        }
        public java.util.List<ListProductsResponseBodyDataRoots> getRoots() {
            return this.roots;
        }

        public ListProductsResponseBodyData setTopCategoryId(Long topCategoryId) {
            this.topCategoryId = topCategoryId;
            return this;
        }
        public Long getTopCategoryId() {
            return this.topCategoryId;
        }

        public ListProductsResponseBodyData setTopCategoryName(String topCategoryName) {
            this.topCategoryName = topCategoryName;
            return this;
        }
        public String getTopCategoryName() {
            return this.topCategoryName;
        }

    }

}
