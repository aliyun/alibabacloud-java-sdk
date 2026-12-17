// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeMetricUnitListResponseBody extends TeaModel {
    /**
     * <p>The status code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>131DD9C8-9A32-4428-AD2E-4E3013B6E3A7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     */
    @NameInMap("Result")
    public java.util.List<DescribeMetricUnitListResponseBodyResult> result;

    /**
     * <p>Indicates whether the operation is successful. Valid values:</p>
     * <ul>
     * <li>true: Successful.</li>
     * <li>false: Failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeMetricUnitListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricUnitListResponseBody self = new DescribeMetricUnitListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeMetricUnitListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeMetricUnitListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeMetricUnitListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeMetricUnitListResponseBody setResult(java.util.List<DescribeMetricUnitListResponseBodyResult> result) {
        this.result = result;
        return this;
    }
    public java.util.List<DescribeMetricUnitListResponseBodyResult> getResult() {
        return this.result;
    }

    public DescribeMetricUnitListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeMetricUnitListResponseBodyResultDescription extends TeaModel {
        /**
         * <p>The Chinese description.</p>
         * 
         * <strong>example:</strong>
         * <p>秒</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The Chinese display name.</p>
         * 
         * <strong>example:</strong>
         * <p>是</p>
         */
        @NameInMap("DisplayNameCn")
        public String displayNameCn;

        /**
         * <p>The English description.</p>
         * 
         * <strong>example:</strong>
         * <p>second</p>
         */
        @NameInMap("En")
        public String en;

        public static DescribeMetricUnitListResponseBodyResultDescription build(java.util.Map<String, ?> map) throws Exception {
            DescribeMetricUnitListResponseBodyResultDescription self = new DescribeMetricUnitListResponseBodyResultDescription();
            return TeaModel.build(map, self);
        }

        public DescribeMetricUnitListResponseBodyResultDescription setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public DescribeMetricUnitListResponseBodyResultDescription setDisplayNameCn(String displayNameCn) {
            this.displayNameCn = displayNameCn;
            return this;
        }
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        public DescribeMetricUnitListResponseBodyResultDescription setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

    }

    public static class DescribeMetricUnitListResponseBodyResult extends TeaModel {
        /**
         * <p>The conversion relationships supported by the current metric unit. The key is the name of the target unit, and the value is the numerical conversion factor. Divide the value in the current unit by this factor to obtain the value in the target unit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;s&quot;:1.0,&quot;minute&quot;:60.0}</p>
         */
        @NameInMap("Conversions")
        public java.util.Map<String, ?> conversions;

        /**
         * <p>The description.</p>
         */
        @NameInMap("Description")
        public DescribeMetricUnitListResponseBodyResultDescription description;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>Name</p>
         */
        @NameInMap("Name")
        public String name;

        public static DescribeMetricUnitListResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            DescribeMetricUnitListResponseBodyResult self = new DescribeMetricUnitListResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public DescribeMetricUnitListResponseBodyResult setConversions(java.util.Map<String, ?> conversions) {
            this.conversions = conversions;
            return this;
        }
        public java.util.Map<String, ?> getConversions() {
            return this.conversions;
        }

        public DescribeMetricUnitListResponseBodyResult setDescription(DescribeMetricUnitListResponseBodyResultDescription description) {
            this.description = description;
            return this;
        }
        public DescribeMetricUnitListResponseBodyResultDescription getDescription() {
            return this.description;
        }

        public DescribeMetricUnitListResponseBodyResult setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
