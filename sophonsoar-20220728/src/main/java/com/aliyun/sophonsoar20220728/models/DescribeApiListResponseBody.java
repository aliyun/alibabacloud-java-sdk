// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribeApiListResponseBody extends TeaModel {
    /**
     * <p>The information about the service.</p>
     */
    @NameInMap("ApiList")
    public java.util.List<DescribeApiListResponseBodyApiList> apiList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeApiListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeApiListResponseBody self = new DescribeApiListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeApiListResponseBody setApiList(java.util.List<DescribeApiListResponseBodyApiList> apiList) {
        this.apiList = apiList;
        return this;
    }
    public java.util.List<DescribeApiListResponseBodyApiList> getApiList() {
        return this.apiList;
    }

    public DescribeApiListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeApiListResponseBodyApiList extends TeaModel {
        /**
         * <p>The link to the API references of the Alibaba Cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxxxx">https://xxxxx</a></p>
         */
        @NameInMap("DocUrl")
        public String docUrl;

        /**
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HideFlag")
        public Boolean hideFlag;

        /**
         * <p>The POP code of the Alibaba Cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>Sas</p>
         */
        @NameInMap("PopCode")
        public String popCode;

        /**
         * <p>The name of the Alibaba Cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud Security Center</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <strong>example:</strong>
         * <p>{&quot;default&quot;:&quot;<a href="https://api.example.com%22,%22full%22:%22https://api.example.com/v1%22%7D">https://api.example.com&quot;,&quot;full&quot;:&quot;https://api.example.com/v1&quot;}</a></p>
         */
        @NameInMap("RequestUrl")
        public java.util.Map<String, ?> requestUrl;

        public static DescribeApiListResponseBodyApiList build(java.util.Map<String, ?> map) throws Exception {
            DescribeApiListResponseBodyApiList self = new DescribeApiListResponseBodyApiList();
            return TeaModel.build(map, self);
        }

        public DescribeApiListResponseBodyApiList setDocUrl(String docUrl) {
            this.docUrl = docUrl;
            return this;
        }
        public String getDocUrl() {
            return this.docUrl;
        }

        public DescribeApiListResponseBodyApiList setHideFlag(Boolean hideFlag) {
            this.hideFlag = hideFlag;
            return this;
        }
        public Boolean getHideFlag() {
            return this.hideFlag;
        }

        public DescribeApiListResponseBodyApiList setPopCode(String popCode) {
            this.popCode = popCode;
            return this;
        }
        public String getPopCode() {
            return this.popCode;
        }

        public DescribeApiListResponseBodyApiList setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public DescribeApiListResponseBodyApiList setRequestUrl(java.util.Map<String, ?> requestUrl) {
            this.requestUrl = requestUrl;
            return this;
        }
        public java.util.Map<String, ?> getRequestUrl() {
            return this.requestUrl;
        }

    }

}
